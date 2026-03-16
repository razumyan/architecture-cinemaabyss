package com.example.cinemaabyss;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.lang.Nullable;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;

@Configuration
@EnableConfigurationProperties(AclProxyProperties.class)
public class AclProxyConfiguration {

    @Bean
    public RestTemplate proxyTemplate() throws Exception {
        var trustAllContext = SSLContext.getInstance("TLS");
        trustAllContext.init(null, new TrustManager[]{
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() {
                        return null;
                    }

                    public void checkClientTrusted(X509Certificate[] certs, String authType) {
                    }

                    public void checkServerTrusted(X509Certificate[] certs, String authType) {
                    }
                }
        }, new SecureRandom());

        var proxyTemplate = new RestTemplate();
        proxyTemplate.setRequestFactory(new SimpleClientHttpRequestFactory() {
            protected HttpURLConnection openConnection(URL url, @Nullable Proxy proxy) throws
                    IOException {
                var urlConnection = (proxy!=null ? url.openConnection(proxy):url.openConnection());
                if (!(urlConnection instanceof HttpURLConnection)) {
                    throw new IllegalStateException("HttpURLConnection required for [" + url + "] but got: " + urlConnection);
                }
                if (urlConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) urlConnection).setSSLSocketFactory(trustAllContext.getSocketFactory());
                }
                return (HttpURLConnection) urlConnection;
            }
        });
        return proxyTemplate;
    }
}
