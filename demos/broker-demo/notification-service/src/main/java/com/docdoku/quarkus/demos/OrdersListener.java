package com.docdoku.quarkus.demos;

import org.eclipse.microprofile.reactive.messaging.Incoming;

import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;

record Order(Long Id, float price) {
};

record OrderError(Long id, String reason) {
};

@ApplicationScoped
public class OrdersListener {

    @Incoming("orders-in")
    public void onOrder(Order o) {
        Log.info("Sending notification for order " + o.Id());
    }

    @Incoming("orders-errors-in")
    public void onError(OrderError err) {
        Log.error("Déso alice commande " + err.id() + " : " + err.reason());
    }

    @Incoming("orders-ok-in")
    public void onOK(Order o) {
        Log.info("Bonjour alice commande " + o.Id() + " prête");
    }
}
