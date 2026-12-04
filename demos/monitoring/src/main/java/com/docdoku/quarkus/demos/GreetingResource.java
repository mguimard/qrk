package com.docdoku.quarkus.demos;

import org.eclipse.microprofile.faulttolerance.CircuitBreaker;

import io.quarkus.logging.Log;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {

        Log.info("Request to /hello");
        mayFail();

        return "Hello from Quarkus REST";
    }

    @CircuitBreaker(requestVolumeThreshold = 20, failureRatio = 0.5)
    public void mayFail() {
        if (Math.random() > 0.5)
            throw new RuntimeException();
    }
}
