package com.docdoku.quarkus.tp;

import java.util.Arrays;
import java.util.List;

import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class OrderService {

    static List<Order> orders = Arrays.asList(
            new Order(1L, 1L, 2),
            new Order(2L, 3L, 5),
            new Order(3L, 2L, 1));

    @Inject
    @RestClient
    ProductResourceClient client;

    public Order getById(Long id) {
        return orders.stream()
                .filter(order -> order.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Retry(maxRetries = 3, delay = 500)
    @Timeout(2000)
    @Fallback(fallbackMethod = "getProductFallback")
    @CircuitBreaker(requestVolumeThreshold = 4, failureRatio = 0.5, delay = 5000)
    public Product getProduct(Long productId) {
        System.out.println("TEST");
        return client.getProduct(productId);
    }

    public Product getProductFallback(Long productId) {
        return new Product(productId, "Unknown product", 0, "Unknown");
    }
}
