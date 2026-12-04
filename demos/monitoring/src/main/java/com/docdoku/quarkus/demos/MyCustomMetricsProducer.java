package com.docdoku.quarkus.demos;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.logging.Log;
import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
@Startup
public class MyCustomMetricsProducer {

    @Inject
    MeterRegistry registry;

    @PostConstruct
    public void init() {
        Log.info("hello quarkus");

        Gauge.builder("temperature_gpu", () -> {
            return Math.random() * 100;
        }).register(registry);

    }

}
