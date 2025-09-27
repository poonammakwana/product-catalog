package com.retail.practice.controller;
import com.retail.practice.dto.ProductRequest;
import com.retail.practice.dto.ProductResponse;
import com.retail.practice.model.Category;
import com.retail.practice.model.Product;
import com.retail.practice.model.ProductIndex;
import com.retail.practice.repository.CategoryRepository;
import com.retail.practice.repository.ProductRepository;
import com.retail.practice.service.ProductService;
import com.retail.practice.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final SearchService searchService;
    private final CategoryRepository categoryRepository;


    @PostMapping
    public ResponseEntity<Product> saveProduct(@RequestBody ProductRequest productRequest){
        return ResponseEntity.ok(productService.create(productRequest));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable String id) {
        var productOpt = productService.findProduct(UUID.fromString(id));
        if (productOpt.isEmpty()) return ResponseEntity.notFound().build();

        var product = productOpt.get();

        return ResponseEntity.ok(new ProductResponse(
                product.getProductId().toString(),
                product.getTitle(),
                product.getBrand(),
                product.getBasePrice(),
                product.getCategory().getCategoryId().toString(),
                product.getProductDetails(),
                product.getCreatedAt()
        ));
    }

    @PostMapping("/category")
    public ResponseEntity<Category> saveCategory(@RequestBody Category category){
        //category.setCategoryId(UUID.randomUUID());
        return ResponseEntity.ok(categoryRepository.save(category));
    }

    @GetMapping("/products/search/{keyword}")
    public ResponseEntity<List<ProductIndex>> saveProductIndex(@PathVariable String keyword){

        List<ProductIndex> products = searchService.searchProducts(keyword);
        return ResponseEntity.ok(products);
    }

}
