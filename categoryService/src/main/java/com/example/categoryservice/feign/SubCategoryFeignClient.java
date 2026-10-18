package com.example.categoryservice.feign;


import com.example.categoryservice.dtos.responce.SubCategoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "subcategory-service", url = "http://localhost:8089")
public interface SubCategoryFeignClient {

    @GetMapping("/subcategories/getone/{id}")
    SubCategoryResponse getSubCategoryById(@PathVariable("id") Long id);
}
