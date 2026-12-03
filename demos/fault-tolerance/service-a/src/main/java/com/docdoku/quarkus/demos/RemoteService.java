package com.docdoku.quarkus.demos;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@ApplicationScoped
@RegisterRestClient(baseUri = "http://localhost:8081")
public interface RemoteService {
    @GET
    @Path("/hello")
    public String hello();

}