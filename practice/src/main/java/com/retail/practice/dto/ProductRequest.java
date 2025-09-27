package com.retail.practice.dto;

import com.retail.practice.model.ProductDetails;

public record ProductRequest(String title, String brand, Double basePrice, String categoryId, ProductDetailsRequest productDetailsRequest) {
}
