package com.docdoku.demos.quarkus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

record Pizza(Long id, String name, float price, String category) {
}

@Path("/pizzas")
public class PizzaResource {

    static List<Pizza> pizzas = new ArrayList<>(List.of(
            new Pizza(1L, "Reine", 12.5f, "tomate"),
            new Pizza(2L, "Saumon", 13.5f, "creme")));

    static AtomicLong i = new AtomicLong(pizzas.size());

    @GET
    @APIResponse(responseCode = "200", description = "Retrieves the list of pizzas")
    public List<Pizza> getPizzas(@QueryParam("category") String category) {
        if (null != category && !category.isEmpty()) {
            return pizzas.stream().filter(p -> category.equals(p.category())).toList();
        }

        return pizzas;
    }

    @GET
    @Path("/{id}")
    public Pizza getPizza(@PathParam("id") Long id) {
        return pizzas.stream().filter(p -> p.id() == id).findFirst().orElseThrow(NotFoundException::new);
    }

    @POST
    public Response addPizza(Pizza p) {
        pizzas.add(new Pizza(i.incrementAndGet(), p.name(), p.price(), p.category()));
        return Response.created(null).build();
    }

}
