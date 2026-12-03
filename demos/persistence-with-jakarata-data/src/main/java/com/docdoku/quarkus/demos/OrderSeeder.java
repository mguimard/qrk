package com.docdoku.quarkus.demos;

import io.quarkus.arc.profile.IfBuildProfile;
import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Startup
@IfBuildProfile("dev")
public class OrderSeeder {

    @PostConstruct
    public void init() {
        seed();
    }

    @Inject
    EntityManager em;

    @Transactional
    public void seed() {

        MyOrderV2 o3 = new MyOrderV2();
        o3.price = 12.0f;
        o3.status = OrderStatus.PENDING;
        em.persist(o3);
        MyOrderV2 o4 = new MyOrderV2();
        o4.price = 12.0f;
        o4.status = OrderStatus.VALIDATED;
        em.persist(o4);

    }

}
