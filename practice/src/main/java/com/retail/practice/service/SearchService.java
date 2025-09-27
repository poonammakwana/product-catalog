package com.retail.practice.service;

import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import com.retail.practice.model.Product;
import com.retail.practice.model.ProductDetails;
import com.retail.practice.model.ProductIndex;
import com.retail.practice.repository.ProductIndexRepository;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {

    private final ElasticsearchOperations operations;

    private final ProductIndexRepository productIndexRepository;

    public SearchService(ProductIndexRepository productIndexRepository, ElasticsearchOperations operations) {
        this.productIndexRepository = productIndexRepository;
        this.operations = operations;
    }

    public ProductIndex saveProductsToIndex(Product product, ProductDetails productDetails) {

        ProductIndex productIndex = new ProductIndex();
        productIndex.setTitle(product.getTitle());
        productIndex.setProductId(product.getProductId());
        productIndex.setBrand(product.getBrand());
        productIndex.setColor(productDetails.getColour());
        productIndex.setCategory(String.valueOf(product.getCategory().getCategoryId()));
        productIndex.setWeight(productDetails.getWeight());
        productIndex.setBasePrice(product.getBasePrice());
        productIndex.setDescription(productDetails.getDescription());
        productIndex.setDimensions(productDetails.getDimensions());
        productIndex.setWarranty(productDetails.getWarranty());
        productIndex.setReturnPolicy(productDetails.getReturnPolicy());
        productIndex.setMaterial(productDetails.getMaterial());
        productIndex.setSize(productDetails.getSize());

        productIndexRepository.save(productIndex);
        return productIndex;
    }

    public List<ProductIndex> searchProducts(String keyword) {
        NativeQuery query = NativeQuery.builder()
                .withQuery(q -> q
                        .multiMatch(m -> m
                                .fields("title", "description", "returnPolicy", "dimensions", "size", "color", "material", "brand")
                                .query(keyword)
                        )
                )
                .build();

        SearchHits<ProductIndex> hits = operations.search(query, ProductIndex.class);

        return hits.stream()
                .map(hit -> hit.getContent())
                .toList();
    }
}
