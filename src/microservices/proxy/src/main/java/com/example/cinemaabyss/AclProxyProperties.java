package com.example.cinemaabyss;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@ConfigurationProperties("app.proxy")
public class AclProxyProperties {
    private static final int DEFAULT_GATEWAY_PERCENT_REQUEST = 100;

    private boolean gradualMigration;

    private URI defaultUpstream;

    private List<AclRouteItem> routes = new ArrayList<>();

    public List<AclRouteItem> getRoutes() {
        return routes;
    }

    void setRoutes(List<AclRouteItem> routes) {
        this.routes = routes;
    }

    public boolean isGradualMigration() {
        return gradualMigration;
    }

    void setGradualMigration(boolean gradualMigration) {
        this.gradualMigration = gradualMigration;
    }

    public URI getDefaultUpstream() {
        return defaultUpstream;
    }

    void setDefaultUpstream(URI defaultUpstream) {
        this.defaultUpstream = defaultUpstream;
    }

    public static class AclRouteItem {
        private String pattern;

        private int weightPercent;

        private URI upstream;

        public String getPattern() {
            return pattern;
        }

        void setPattern(String pattern) {
            this.pattern = pattern;
        }

        public int getWeightPercent() {
            return weightPercent;
        }

        void setWeightPercent(Integer weightPercent) {
            this.weightPercent = Objects.requireNonNullElse(weightPercent, DEFAULT_GATEWAY_PERCENT_REQUEST);
        }

        public URI getUpstream() {
            return upstream;
        }

        void setUpstream(URI upstream) {
            this.upstream = upstream;
        }
    }
}
