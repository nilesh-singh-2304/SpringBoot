package com.javaProj.javaProj.repository;

import java.util.List;

import org.hibernate.query.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import com.javaProj.javaProj.entity.OrderEntity;

public interface OrderRepository extends MongoRepository<OrderEntity,String> {

    //exactly like the jpa repo we can write custom methods and we also have provision for the query methods
    //like we wil get findByStatus automatically
    List<OrderEntity> findByStatus(String status);
    List<OrderEntity> findByStatusAndQuantityGreaterThan(String status , int quantity);
    org.springframework.data.domain.Page<OrderEntity> findByStatus(String status, Pageable pageable);


    //hm jpa ki trh he khud ki bhi queries daal skte hh @Query annotation ka use krk

    @Query("{ 'status': ?0, 'totalPrice': { $gte: ?1 } }")
    List<OrderEntity> findPendingOrdersAbovePrice(String status, double minPrice);

    @Query("{ 'status': :#{#status}, 'quantity': { $gt: :#{#minQty} } }")
    List<OrderEntity> findActiveOrders(@Param("status") String status, @Param("minQty") int minQuantity);

    
}
