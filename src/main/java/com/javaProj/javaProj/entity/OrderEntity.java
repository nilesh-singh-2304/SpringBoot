package com.javaProj.javaProj.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import com.nimbusds.openid.connect.sdk.claims.Address;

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

    private AddressEntity address;   //Embedding documents
    //embedding hme tb use krni chahye jb hme pta ho ki hmari mapping one to few hh
    //it causes denormalization in our DB i.e. agr hme ek jgh p change krna hua toh hr jgh changes krn pdenge
    //this causes redundancy in the code

    //to avoid this we can use referencing
    @DBRef(lazy = true)
    private List<ProductEntity> products;
}
