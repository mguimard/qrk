package com.docdoku.quarkus.demos;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/orders")
public class OrderResource {

    @Inject
    MyOrderRepository repo;

    @GET
    public List<MyOrderV2> getOrders() {
        return repo.findAll().toList();

        // return MyOrderV2.listAll();
    }

    @GET
    @Path("/pending")
    public List<MyOrderV2> getPendingOrders() {
        return repo.getOrdersByStatus(OrderStatus.PENDING);
        // return MyOrder.find("status", OrderStatus.PENDING).list();
    }
}
