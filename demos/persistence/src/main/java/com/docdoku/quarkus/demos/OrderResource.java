package com.docdoku.quarkus.demos;

import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/orders")
public class OrderResource {

    @GET
    public List<MyOrder> getOrders() {
        return MyOrder.listAll();
    }

    @GET
    @Path("/pending")
    public List<MyOrder> getPendingOrders() {
        return MyOrder.find("status", OrderStatus.PENDING).list();
    }
}
