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
        /*
         * Order o = new Order();
         * // o.id = 1L;
         * o.price = 10.0f;
         * o.status = OrderStatus.PENDING;
         * 
         * em.persist(o);
         * 
         * Order o2 = new Order();
         * // o2.id = 2L;
         * o2.price = 10.0f;
         * o2.status = OrderStatus.VALIDATED;
         * 
         * em.persist(o2);
         */

        MyOrder o = new MyOrder();
        // o.id = 1L;
        o.price = 10.0f;
        o.status = OrderStatus.PENDING;

        o.persist();

        MyOrder o2 = new MyOrder();
        // o.id = 1L;
        o2.price = 10.0f;
        o2.status = OrderStatus.VALIDATED;

        o2.persist();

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
