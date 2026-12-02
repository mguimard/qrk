package com.docdoku.demos;

import io.quarkus.logging.Log;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ScheduledTask {

    @Scheduled(every = "2s")
    public void log() {
        Log.info("Hello world");
    }
}
