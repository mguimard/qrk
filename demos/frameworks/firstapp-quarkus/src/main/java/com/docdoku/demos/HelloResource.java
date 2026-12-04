package com.docdoku.demos;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import com.docdoku.demos.ServiceProducer.MyService;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class HelloResource {

    @ConfigProperty(name = "my.app.message")
    String message;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return message;
    }

    @GET
    @Path("/{name}")
    @Produces(MediaType.TEXT_PLAIN)
    public String helloName(@PathParam("name") String name) {
        return "Hello " + name;
    }

    @Inject
    MyService myService;

    @GET
    @Path("/dev")
    @Produces(MediaType.TEXT_PLAIN)
    public String helloForDev() {
        return "Hello from profile " + myService.doWork();
    }
}