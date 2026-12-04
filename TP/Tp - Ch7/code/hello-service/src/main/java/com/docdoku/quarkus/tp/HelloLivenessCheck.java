package com.docdoku.quarkus.tp;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;

@Liveness
public class HelloLivenessCheck implements HealthCheck {

    @ConfigProperty(name = "hello.service.enabled")
    Boolean helloServiceEnabled;

    @Override
    public HealthCheckResponse call() {
        if (helloServiceEnabled) {
            return HealthCheckResponse.up("Service is living");
        }

        return HealthCheckResponse.down("Service is dead");
    }

}
