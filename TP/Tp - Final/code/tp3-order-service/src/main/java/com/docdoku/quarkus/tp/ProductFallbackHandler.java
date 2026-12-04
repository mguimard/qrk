package com.docdoku.quarkus.tp;

import org.eclipse.microprofile.faulttolerance.ExecutionContext;
import org.eclipse.microprofile.faulttolerance.FallbackHandler;
import org.jboss.resteasy.reactive.ClientWebApplicationException;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductFallbackHandler implements FallbackHandler<Product> {
    @Override
    public Product handle(ExecutionContext context) {
        return switch (context.getFailure()) {
            case ClientWebApplicationException w when w.getResponse().getStatus() == 404 ->
                new Product(0L, "Product not found", 0, null);
            default -> throw new RuntimeException(context.getFailure());
        };
    }
}
