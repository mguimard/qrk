package com.docdoku.quarkus.demos;

import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

import jakarta.enterprise.context.ApplicationScoped;

@Readiness
@ApplicationScoped
public class MyReadyCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        // checks...
        if (Math.random() > 0.5) {
            return HealthCheckResponse.up("OK im ready!");
        }
        return HealthCheckResponse.down("Oh nooo!");

    }

}
