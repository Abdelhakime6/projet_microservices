package org.pcworld.microservicea;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@SpringBootApplication
@RestController
public class MicroserviceAApplication {


        @Value("${app.service.name}")
        private String serviceName;

        @Value("${app.service.description}")
        private String serviceDescription;

        @Value("${database.url}")
        private String databaseUrl;

        @Value("${external.api.url}")
        private String apiUrl;

        // Conversion d'une liste séparée par des virgules en List<String>
        @Value("#{'${app.features}'.split(',')}")
        private List<String> features;

        public static void main(String[] args) {
            SpringApplication.run(MicroserviceAApplication.class, args);
        }


        @GetMapping("/info")
        public Map<String, Object> getServiceInfo() {
            return Map.of(
                    "name", serviceName,
                    "description", serviceDescription,
                    "databaseUrl", databaseUrl,
                    "apiUrl", apiUrl,
                    "features", features,
                    "featureCount", features.size()
            );
        }

        /**
         * Endpoint de santé simple
         * Accessible via GET /health
         */
        @GetMapping("/health")
        public String health() {
            return serviceName + " is running!";
        }

        /**
         * Endpoint pour tester la configuration du cache
         */
        @GetMapping("/config")
        public Map<String, Object> getConfig() {
            return Map.of(
                    "cacheEnabled", "${cache.enabled}".equals("true"),
                    "cacheTtl", "${cache.ttl}",
                    "apiTimeout", "${external.api.timeout}",
                    "apiRetries", "${external.api.retries}"
            );
        }
    }