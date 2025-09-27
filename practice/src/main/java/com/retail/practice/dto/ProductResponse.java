package com.retail.practice.dto;

import com.retail.practice.model.ProductDetails;

import java.time.LocalDateTime;

public record ProductResponse(String productId, String title, String brand, Double basePrice, String categoryId, ProductDetails productDetails, LocalDateTime createdAt) {
}
