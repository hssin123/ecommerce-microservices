package org.example.productservice.feign;

import org.example.productservice.dtos.CategoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "category-service", url = "http://localhost:8088")
public interface CategoryFeignClient {
    @GetMapping("/categories/{id}")
    CategoryResponse getCategoryById(@PathVariable("id") Long categoryId);
}
