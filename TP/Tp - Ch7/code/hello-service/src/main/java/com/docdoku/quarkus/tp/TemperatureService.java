package com.docdoku.quarkus.tp;

import java.util.Random;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TemperatureService {

    @Inject
    MeterRegistry meterRegistry;

    private Random ran = new Random();

    @Startup
    public void onStartup() {
        System.out.println("Temperature service created");

        Gauge.builder("my_app_temperature", () -> ran.nextInt(100))
                .tag("sensor", "CPU")
                .description("Température fictive du processeur")
                .register(meterRegistry);

        Gauge.builder("my_app_temperature", () -> ran.nextInt(100))
                .tag("sensor", "RAM")
                .description("Température fictive de la RAM")
                .register(meterRegistry);

        Gauge.builder("my_app_temperature", () -> ran.nextInt(100))
                .tag("sensor", "GPU")
                .description("Température fictive du GPU")
                .register(meterRegistry);
    }

}
