package com.docdoku.quarkus.demos;

import java.util.List;

import jakarta.data.repository.Query;
import jakarta.data.repository.Repository;

@Repository
public interface MyOrderRepository {
    @Query("where status = :status")
    public List<MyOrder> getOrdersByStatus(OrderStatus status);
}
