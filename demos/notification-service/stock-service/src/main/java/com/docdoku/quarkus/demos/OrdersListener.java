package com.docdoku.quarkus.demos;

import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import io.quarkus.logging.Log;
import io.smallrye.faulttolerance.api.AsynchronousNonBlocking;
import io.vertx.core.Future;
import jakarta.enterprise.context.ApplicationScoped;

record Order(Long Id, float price) {
};

record OrderError(Long id, String reason) {
};

@ApplicationScoped
public class OrdersListener {

    @Channel("orders-errors-out")
    Emitter<OrderError> errors;

    @Incoming("orders-in")
    public void onOrder(Order o) {
        Log.info("Reserving stock for order " + o.Id());
        reserveStock(o);
    }

    @AsynchronousNonBlocking
    // @RunOnVirtualThread
    Future<Void> reserveStock(Order o) {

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
        }

        return null;
    }

}
