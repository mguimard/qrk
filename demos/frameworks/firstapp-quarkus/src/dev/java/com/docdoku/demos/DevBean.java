package com.docdoku.demos;

import io.quarkus.arc.profile.IfBuildProfile;
import io.quarkus.logging.Log;
import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@IfBuildProfile("dev")
@ApplicationScoped
@Startup
public class DevBean {
    @PostConstruct
    public void init() {
        Log.info("Running the dev bean");
    }
}
