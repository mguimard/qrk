package com.docdoku.quarkus.demos;

import java.time.temporal.ChronoUnit;

import org.eclipse.microprofile.faulttolerance.Bulkhead;
import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.faulttolerance.exceptions.BulkheadException;
import org.eclipse.microprofile.faulttolerance.exceptions.CircuitBreakerOpenException;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/hello")
public class GreetingResource {

    @Inject
    @RestClient
    RemoteService client;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response hello() {

        try {
            String result = call(); // try catch ?
            return Response.ok("Hello from service A " + result).build();
        } catch (BulkheadException e) {
            return Response.status(503).build();
        } catch (CircuitBreakerOpenException e) {
            return Response.status(503).build();
        } /*
           * catch (TimeoutException e) {
           * return Response.status(418).build();
           * }
           */

    }

    @Bulkhead(value = 2) // BulkheadException
    public String callVersionBulhead() {
        return client.hello();
    }

    @Retry(maxRetries = 5, delay = 500, delayUnit = ChronoUnit.MILLIS, retryOn = {
            ProcessingException.class }, abortOn = NotFoundException.class)
    public String callVersionRetry() {
        Log.info("Trying ....");
        return client.hello();
    }

    @Timeout(value = 1000, unit = ChronoUnit.MILLIS) // TimeoutException
    public String callVersionTimeout() {
        Log.info("Trying ....");
        return client.hello();
    }

    @Fallback(fallbackMethod = "fallback")
    public String callVersionFallback() {
        Log.info("Trying ....");
        return client.hello();
    }

    public String fallback() {
        return "B is off";
    }

    @CircuitBreaker(requestVolumeThreshold = 10, failureRatio = 0.5)
    @Retry(maxRetries = -1, abortOn = { CircuitBreakerOpenException.class })
    public String call() {
        Log.info("Trying ....");
        return client.hello();
    }

}
