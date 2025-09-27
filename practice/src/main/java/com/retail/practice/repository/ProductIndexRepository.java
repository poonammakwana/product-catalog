package com.retail.practice.repository;

import com.retail.practice.model.ProductIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductIndexRepository extends ElasticsearchRepository<ProductIndex, UUID> {

    Iterable<ProductIndex> findByTitleContainingOrBrandContaining(String title, String brand);
}
