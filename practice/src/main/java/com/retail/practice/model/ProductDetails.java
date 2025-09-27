package com.retail.practice.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.util.UUID;

@Entity
@Table(name = "product_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDetails {

    @Id
    private UUID productId;

    @OneToOne
    @MapsId   // tells JPA to reuse the productId as PK + FK
    @JoinColumn(name = "product_id")
    @JsonBackReference
    private Product product;

    String description;
    String warranty;
    String returnPolicy;
    long weight;
    String colour;
    String dimensions;
    String size;
    String material;
    File images;

}
