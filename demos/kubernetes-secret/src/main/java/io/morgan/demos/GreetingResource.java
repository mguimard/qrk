package io.morgan.demos;

import java.io.IOException;
import java.nio.file.Files;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @ConfigProperty(name = "app.db.password")
    String db_password;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello world";
    }

    @GET
    @Path("/var")
    @Produces(MediaType.TEXT_PLAIN)
    public String pass() {
        return db_password;
    }

    @GET
    @Path("/file")
    @Produces(MediaType.APPLICATION_JSON)
    public String file() throws IOException {
        var path = java.nio.file.Path.of("/etc/my-app/credentials.json");
        return Files.readString(path);
    }

}
