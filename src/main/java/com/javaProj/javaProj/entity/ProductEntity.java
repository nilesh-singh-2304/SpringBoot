package com.javaProj.javaProj.entity;

import java.util.List;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Document(collection = "products")
public class ProductEntity {

     @Id
    private String id;

    private String name;

    @Indexed
    private String category;

    @Indexed
    private double price;

    private List<String> tags;
    private int stock;
    private double reviews;
}
