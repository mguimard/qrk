package com.docdoku.quarkus.tp;

import io.quarkus.kafka.client.serialization.ObjectMapperDeserializer;

public class OrderDeserializer extends ObjectMapperDeserializer<Order> {

    // Le constructeur sans argument requis par l'infrastructure Kafka
    public OrderDeserializer() {
        super(Order.class);
    }
}