package com.example.cinemaabyss;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.util.Random;
import java.util.UUID;

@Component
public class AclProxyFilter extends OncePerRequestFilter {
    private final RestTemplate proxyTemplate;

    private final AclProxyProperties aclProxyProperties;

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    private final Random RND = new Random();

    public AclProxyFilter(RestTemplate proxyTemplate, AclProxyProperties aclProxyProperties) {
        this.proxyTemplate = proxyTemplate;
        this.aclProxyProperties = aclProxyProperties;
    }

    private static URI buildGatwayUrl(HttpServletRequest request, URI gateway, String path) {
        return UriComponentsBuilder.fromUri(gateway)
                .path(path)
                .replaceQuery(request.getQueryString())
                .build()
                .toUri();
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws IOException {
        var targetUri = buildTargetUrl(request);
        try {
            var requestEntity = new RequestEntity<>(
                    getRequestBody(request), copyRequestHeaders(request), HttpMethod.valueOf(request.getMethod()), targetUri);

            var responseEntity = proxyTemplate.exchange(requestEntity, byte[].class);

            copyResponse(responseEntity, response);
        } catch (Exception e) {
            handleProxyError(e, response);
        }
    }

    private byte[] getRequestBody(HttpServletRequest request) throws IOException {
        if (request.getContentLength() > 0) {
            return request.getInputStream().readAllBytes();
        }
        return null;
    }

    private HttpHeaders copyRequestHeaders(HttpServletRequest request) {
        var headers = new HttpHeaders();

        var headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            var headerName = headerNames.nextElement();
            var headerValues = request.getHeaders(headerName);

            if (shouldSkipRequestHeader(headerName)) {
                continue;
            }

            while (headerValues.hasMoreElements()) {
                headers.add(headerName, headerValues.nextElement());
            }
        }

        return headers;
    }

    private boolean shouldSkipRequestHeader(String headerName) {
        var lowerHeader = headerName.toLowerCase();
        return lowerHeader.equals("host") ||
                lowerHeader.startsWith("x-forwarded-") ||
                lowerHeader.equals("transfer-encoding");
    }

    private boolean shouldSkipResponseHeader(String headerName) {
        var lowerHeader = headerName.toLowerCase();
        return lowerHeader.equals("host") ||
                lowerHeader.equals("transfer-encoding");
    }

    private void copyResponse(ResponseEntity<byte[]> responseEntity,
                              HttpServletResponse response) throws IOException {

        response.setStatus(responseEntity.getStatusCode().value());

        responseEntity.getHeaders()
                .forEach((headerName, values) -> {
                    if (!shouldSkipResponseHeader(headerName)) {
                        for (var value : values) {
                            response.addHeader(headerName, value);
                        }
                    }
                });

        var body = responseEntity.getBody();
        if (body!=null) {
            response.getOutputStream().write(body);
        }
    }

    private void handleProxyError(Exception e, HttpServletResponse response)
            throws IOException {
        var logId = UUID.randomUUID();
        logger.error("Proxy error: %s".formatted(logId), e);
        response.setStatus(HttpServletResponse.SC_BAD_GATEWAY);
        response.getWriter().write("Proxy error: %s%n".formatted(logId));
    }

    private URI buildTargetUrl(HttpServletRequest request) {
        var path = request.getRequestURI();
        for (var aclRouteItem : aclProxyProperties.getRoutes()) {
            if (pathMatcher.match(aclRouteItem.getPattern(), path)) {
                if (aclProxyProperties.isGradualMigration()) {
                    return buildGatwayUrl(request, aclRouteItem.getUpstream(), path);
                }
                var score = RND.nextInt(100);
                if (score < aclRouteItem.getWeightPercent()) {
                    logger.info("going to the route GW with score %d of %d".formatted(score, aclRouteItem.getWeightPercent()));
                    return buildGatwayUrl(request, aclRouteItem.getUpstream(), path);
                } else {
                    logger.info("going to the default GW with score %d of %d".formatted(score, aclRouteItem.getWeightPercent()));
                    return buildGatwayUrl(request, aclProxyProperties.getDefaultUpstream(), path);
                }
            }
        }
        return buildGatwayUrl(request, aclProxyProperties.getDefaultUpstream(), path);
    }
}
