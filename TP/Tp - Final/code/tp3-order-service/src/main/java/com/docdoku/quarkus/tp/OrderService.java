package com.docdoku.quarkus.tp;

import java.util.Arrays;
import java.util.List;

import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.ClientWebApplicationException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.ProcessingException;

@ApplicationScoped
public class OrderService {
    static List<Order> orders = Arrays.asList(
            new Order(1L, 1L, 2),
            new Order(2L, 3L, 5),
            new Order(3L, 2L, 1),
            new Order(4L, 2564684531L, 1)); // 404 purpose

    @Inject
    @RestClient
    ProductResourceClient client;

    public Order getById(Long id) {
        return orders.stream()
                .filter(order -> order.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    @CircuitBreaker(requestVolumeThreshold = 20, failureRatio = 0.5, skipOn = ClientWebApplicationException.class)
    @Fallback(value = ProductFallbackHandler.class, applyOn = ClientWebApplicationException.class)
    @Retry(retryOn = ProcessingException.class, maxRetries = 5, maxDuration = 1000, abortOn = ClientWebApplicationException.class)
    public Product getProduct(Long productId) {
        return client.getProduct(productId);
    }

}
