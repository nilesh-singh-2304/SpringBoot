package com.javaProj.javaProj.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

//in case of mongodb we use @Document instead of @Data

@Data
@Builder
@CompoundIndex(name = "idx_quantity_status" , def = "{'quantity' : 1 , 'status' : 1}")    //1 -> scending m sort , -1 se descending m sort
@Document(collection = "orders") //by default collection name ho jyega = class name
public class OrderEntity {

    @Id
    private String id;

    private Integer quantity;

    private Double price;

    @Indexed                //kisi bhi field pr indexing krn k lie
    private String status;


    //inhe enable krn k lie mongo config  timestamps ko enable krna hota h 
    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
