package com.docdoku.quarkus.demos;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.docdoku.quarkus.demos.MyRemoteService.Pizza;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/orders")
public class OrderResource {

    @Inject
    @RestClient
    MyRemoteService remoteService;

    @POST
    public String newOrder() {
        List<Pizza> pizzas = remoteService.getPizzas("creme");
        return "Order OK : " + pizzas.size();
    }
}
