package com.javaProj.javaProj.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.javaProj.javaProj.entity.OrderEntity;

public interface OrderRepository extends MongoRepository<OrderEntity,String> {

    List<OrderEntity> findByStatus(String status);

    List<OrderEntity> findByStatusAndQuantityGreaterThan(String status , int quantity);

    Page<OrderEntity> findByStatus(String status, Pageable pageable);

    @Query("{ 'status': ?0, 'totalPrice': { $gte: ?1 } }")
    List<OrderEntity> findPendingOrdersAbovePrice(String status, double minPrice);

    @Query("{ 'status': ?0, 'quantity': { $gt: ?1 } }")
    List<OrderEntity> findActiveOrders(String status, int minQuantity);

    //for embeddings , we can do somethiing like : 
    List<OrderEntity> findByAddressCity(String city);

}
