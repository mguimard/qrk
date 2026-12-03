package com.docdoku.quarkus.demos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MyOrderV2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public float price;
    public OrderStatus status;
}
