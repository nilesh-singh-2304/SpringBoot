package com.javaProj.javaProj.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.javaProj.javaProj.entity.OrderEntity;
import com.javaProj.javaProj.entity.ProductEntity;

public interface ProductRepository extends MongoRepository<ProductEntity,String> {

    @Query(value = "{ 'address.city': ?0 }", fields = "{ 'products': 0 }")        //done to do projection , not product is set to 0 => products will not come 
    List<OrderEntity> findOrdersInCityWithoutProducts(String city);
    
}