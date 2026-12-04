package com.docdoku.demos;

import io.quarkus.arc.profile.IfBuildProfile;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

@ApplicationScoped
public class ServiceProducer {

    public interface MyService {
        String doWork();
    }

    public class DevService implements MyService {
        public String doWork() {
            return "dev";
        }
    }

    public class ProdService implements MyService {
        public String doWork() {
            return "prod";
        }
    }

    @Produces
    @IfBuildProfile("dev") // seulement sur un bean ou une method producer
    MyService producesDevService() {
        return new DevService();
    }

    @Produces
    @IfBuildProfile("prod")
    MyService producesProdService() {
        return new ProdService();
    }

}
