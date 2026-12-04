package com.docdoku.quarkus.demos;

import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

record Order(Long Id, float price) {
};

@Path("/orders")
public class OrderResource {

    @Channel("orders-out")
    Emitter<Order> emitter;

    long i = 0;

    @POST
    public Response newOrder() {

        emitter.send(new Order(++i, 10.0f));

        return Response.created(null).build();
    }
}
