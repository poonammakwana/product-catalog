package com.retail.practice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.util.UUID;

@Document(indexName = "products", createIndex = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductIndex {

    @Id
    private UUID productId;

    @Field(type = FieldType.Text)      // Full-text search
    private String title;

    @Field(type = FieldType.Keyword)   // Exact match & aggregations
    private String brand;

    @Field(type = FieldType.Double)    // Numeric field
    private Double basePrice;

    @Field(type = FieldType.Keyword)   // Exact category match
    private String category;

    @Field(type = FieldType.Text)      // Full-text search
    private String description;

    @Field(type = FieldType.Text)
    private String warranty;

    @Field(type = FieldType.Text)
    private String returnPolicy;

    @Field(type = FieldType.Long)   // Usually exact values (e.g., "1kg")
    private Long weight;

    @Field(type = FieldType.Keyword)   // e.g., "10x5x2 cm"
    private String dimensions;

    @Field(type = FieldType.Keyword)   // e.g., "Red", "Blue"
    private String color;

    @Field(type = FieldType.Keyword)   // e.g., "M", "L", "XL"
    private String size;

    @Field(type = FieldType.Keyword)   // e.g., "Cotton", "Leather"
    private String material;

    @Field(type = FieldType.Keyword)   // Array of URLs, stored as keywords
    private String[] images;

}
