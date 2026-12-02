package com.docdoku.quarkus.demos;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@RegisterRestClient(baseUri = "http://localhost:8080")
public interface MyRemoteService {

    @GET
    @Path("/pizzas")
    List<Pizza> getPizzas(@QueryParam("category") String category);

    static record Pizza(Long id, String name, float price, String category) {
    }
}
