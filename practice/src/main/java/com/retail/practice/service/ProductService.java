package com.retail.practice.service;

import com.retail.practice.dto.ProductRequest;
import com.retail.practice.model.Category;
import com.retail.practice.model.Product;
import com.retail.practice.model.ProductDetails;
import com.retail.practice.repository.CategoryRepository;
import com.retail.practice.repository.ProductRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SearchService searchService;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository, SearchService searchService) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.searchService = searchService;
    }

    public Product create(ProductRequest productRequest) {

        //fetch product category
        Category category = categoryRepository.findByCategoryId(UUID.fromString(productRequest.categoryId())).orElse(null);
        Product product = new Product();
        if(category != null){
            product = Product.builder()
                    .title(productRequest.title())
                    .brand(productRequest.brand())
                    .basePrice(productRequest.basePrice())
                    .category(category)
                    .createdAt(LocalDateTime.now())
                    .build();
            ProductDetails productDetails = productRequest.productDetailsRequest().getProductDetails(productRequest.productDetailsRequest());
            productDetails.setProduct(product);
            product.setProductDetails(productDetails);

            CompletableFuture<Product> mysql = saveToMysqlAsync(product);           // 80ms - starts immediately
            CompletableFuture<Void> elastic = saveToElasticsearchAsync(product, productDetails);        // 70ms - starts immediately
            CompletableFuture.allOf(mysql, elastic).join();

            return mysql.join();
        }

        return product;
    }


    @Async("productTaskExecutor")  // ← This makes it run on separate thread
    public CompletableFuture<Product> saveToMysqlAsync(Product product) {
        System.out.println("💾 MySQL thread: " + Thread.currentThread().getName()); // Same as main thread
        // This blocks the main thread for 80ms
        Product saved = productRepository.save(product);
        return CompletableFuture.completedFuture(saved);
    }

    @Async("productTaskExecutor")  // ← This makes it run on separate thread
    public CompletableFuture<Void> saveToElasticsearchAsync(Product product, ProductDetails productDetails) {
        System.out.println("🔍 Elastic thread: " + Thread.currentThread().getName()); // Same as main thread
        // This blocks the main thread for another 70ms (after MySQL completes)
        searchService.saveProductsToIndex(product, productDetails);
        return CompletableFuture.completedFuture(null);
    }


    public Optional<Product> findProduct(UUID id) {

        return productRepository.findByProductId(id);
    }
}
