package com.docdoku.quarkus.tp;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus live coding!";
    }

    @GET
    @Path("/{name}")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(summary = "Greets a user name", description = "This will show a custom greet message")
    @Parameter(name = "name", description = "The name to greet", required = true, content = @Content(example = "Alice"))
    @APIResponse(responseCode = "200", description = "Success", content = @Content(mediaType = "application/json", example = "Hello Alice"))
    @APIResponse(responseCode = "400", description = "Oops error")
    @APIResponse(responseCode = "404", description = "Name cannot be found")
    public String hello(@PathParam(value = "name") String name) {
        return "Hello " + name + "!";
    }
}
