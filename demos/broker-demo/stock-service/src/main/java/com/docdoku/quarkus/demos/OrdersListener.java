package com.docdoku.quarkus.demos;

import java.util.concurrent.CompletableFuture;

import org.eclipse.microprofile.context.ManagedExecutor;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

record Order(Long Id, float price) {
};

record OrderError(Long id, String reason) {
};

@ApplicationScoped
public class OrdersListener {

    @Channel("orders-errors-out")
    Emitter<OrderError> errors;

    @Channel("orders-ok-out")
    Emitter<Order> ok;

    @Inject
    ManagedExecutor executor;

    @Incoming("orders-in")
    public void onOrder(Order o) {
        Log.info("Reserving stock for order " + o.Id());
        CompletableFuture.runAsync(() -> {
            reserveStock(o);
        }, executor);

    }

    // @RunOnVirtualThread
    public void reserveStock(Order o) {

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (Math.random() > 0.5) {
            Log.info("Erreur pour la commande " + o.Id());
            errors.send(new OrderError(o.Id(), "Pas en stock"));
        } else {
            Log.info("Stock ok : " + o.Id());
            ok.send(o);
        }
    }

}
