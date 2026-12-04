package com.docdoku.quarkus.demos;

import org.eclipse.microprofile.reactive.messaging.Incoming;

import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;

record OrderError(Long id, String reason) {
};

@ApplicationScoped
public class OrderListener {

    @Incoming("orders-errors-in")
    public void onError(OrderError err) {
        // compensation locale
        // marquer la commande err.id() commme failed
        Log.error("Cancelling order " + err.id());
    }

    @Incoming("orders-ok-in")
    public void onOrderOk(Order o) {
        Log.info("Validating order " + o.Id() + " OK ");
    }
}
