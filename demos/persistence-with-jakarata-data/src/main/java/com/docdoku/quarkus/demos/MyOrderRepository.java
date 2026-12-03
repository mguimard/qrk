package com.docdoku.quarkus.demos;

import java.util.List;

import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Query;
import jakarta.data.repository.Repository;

@Repository
public interface MyOrderRepository extends CrudRepository<MyOrderV2, Long> {
    @Query("where status = :status")
    public List<MyOrderV2> getOrdersByStatus(OrderStatus status);
}
