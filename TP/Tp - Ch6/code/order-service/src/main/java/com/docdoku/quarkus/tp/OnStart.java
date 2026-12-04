package com.docdoku.quarkus.tp;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OnStart {

    @ConfigProperty(name = "kafka.bootstrap.servers")
    String kafkaServer;

    @Startup
    void init() {
        System.out.println("Application starts");
        System.out.println("Kafka: " + kafkaServer);
    }

}