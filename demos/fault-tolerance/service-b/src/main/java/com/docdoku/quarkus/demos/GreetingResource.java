package com.docdoku.quarkus.demos;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() throws InterruptedException {

        // Thread.sleep((long) (Math.random() * 10000));
        if (Math.random() > 0.5)
            throw new BadRequestException();

        return "Hello from service B";
    }
}
