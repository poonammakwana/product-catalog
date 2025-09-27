package com.retail.practice.dto;

import com.retail.practice.model.ProductDetails;

public record ProductDetailsRequest(String description, String warranty, String returnPolicy, long weight, String colour, String dimensions, String size, String material) {

    public ProductDetails getProductDetails(ProductDetailsRequest productDetailsRequest) {

        ProductDetails productDetails = new ProductDetails();
        productDetails.setDescription(productDetailsRequest.description);
        productDetails.setWarranty(productDetailsRequest.warranty);
        productDetails.setReturnPolicy(productDetailsRequest.returnPolicy);
        productDetails.setWeight(productDetailsRequest.weight);
        productDetails.setColour(productDetailsRequest.colour);
        productDetails.setDimensions(productDetailsRequest.dimensions);
        productDetails.setSize(productDetailsRequest.size);
        productDetails.setMaterial(productDetailsRequest.material);
        return productDetails;
    }
}
