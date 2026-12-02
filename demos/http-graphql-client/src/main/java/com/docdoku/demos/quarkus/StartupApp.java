package com.docdoku.demos.quarkus;

import java.util.List;

import com.docdoku.demos.quarkus.GraphQLClient.Pizza;

import io.quarkus.logging.Log;
import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@Startup
@ApplicationScoped
public class StartupApp {

    @Inject
    GraphQLClient client;

    @PostConstruct
    public void init() {
        List<Pizza> pizzas = client.getPizza();
        Log.info("Il y a " + pizzas.size() + " pizzas");
    }

}
