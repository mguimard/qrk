package com.docdoku.quarkus.tp;

import org.eclipse.microprofile.faulttolerance.exceptions.CircuitBreakerOpenException;

import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/orders")
public class OrderResource {

    @Inject
    OrderService orderService;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response order(Long id) {
        Order order = orderService.getById(id);

        if (order == null) {
            Log.error("Order not found " + id);
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        try {
            Product product = orderService.getProduct(order.productId());

            /*
             * // never null since the fallback on 404 was added
             * if (product == null) {
             * Log.error("Product not found " + order.productId());
             * return Response.status(Response.Status.NOT_FOUND).build();
             * }
             */

            OrderResponse response = new OrderResponse(
                    order.id(),
                    product,
                    order.quantity());

            return Response.ok(response).build();

        } catch (CircuitBreakerOpenException | ProcessingException e) {
            Log.error("503:" + e.getMessage());
            return Response.status(503).build();
        } catch (Exception e) {
            Log.error("Unhandled exception: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            return Response.status(500).build();
        }
    }
}
