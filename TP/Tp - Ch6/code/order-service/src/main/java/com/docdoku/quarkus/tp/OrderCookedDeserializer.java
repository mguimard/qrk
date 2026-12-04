package com.docdoku.quarkus.tp;

import io.quarkus.kafka.client.serialization.ObjectMapperDeserializer;

public class OrderCookedDeserializer extends ObjectMapperDeserializer<OrderCooked> {

    // Le constructeur sans argument requis par l'infrastructure Kafka
    public OrderCookedDeserializer() {
        super(OrderCooked.class);
    }
}