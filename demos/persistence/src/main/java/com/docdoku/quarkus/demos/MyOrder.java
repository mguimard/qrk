package com.docdoku.quarkus.demos;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MyOrder extends PanacheEntityBase {

    //

    //
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public float price;
    public OrderStatus status;
}
