package com.docdoku.quarkus.demos;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/reactive")
public class ReactiveResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Uni<String> hello() {
        return Uni.createFrom()
                .item("Hello from Uni")
                .onFailure()
                .recoverWithItem("never used");
    }

    @Path("/sse")
    @Produces(MediaType.SERVER_SENT_EVENTS)
    public Multi<Integer> numbers() {
        return Multi.createFrom()
                .ticks()
                .every(Duration.ofSeconds(1))
                .map(t -> t.intValue());
    }

    // canal multi
    AtomicInteger i = new AtomicInteger();

    @Path("/add")
    @POST
    public void add() {
        i.getAndIncrement();
    }

    @Path("/read")
    @Produces(MediaType.SERVER_SENT_EVENTS)
    public Multi<Integer> read() {
        return Multi.createFrom()
                .ticks()
                .every(Duration.ofSeconds(1))
                .map(t -> i.get());
    }

    @Path("/remote")
    @GET
    public Uni<String> callClient() {
        // ....
        return Uni.combine().all()
                .unis(hello(), fakeRestClientCall())
                .asTuple()
                .map(t -> t.getItem1() + " : " + t.getItem2());
    }

    private Uni<String> fakeRestClientCall() {
        return Uni.createFrom()
                .item("Hello from remote client");
    }

    @Path("/async")
    @GET
    public Uni<String> asyncTest() {

        return Uni
                .createFrom()
                .item(() -> {
                    // code..
                    //
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    return "hello";
                })
                .onItem()
                .transform(String::toUpperCase)
                .onFailure()
                .recoverWithItem(() -> {
                    /// async ??
                    return "";
                });
    }

}
