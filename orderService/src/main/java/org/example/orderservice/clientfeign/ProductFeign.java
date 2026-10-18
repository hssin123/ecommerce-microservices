package org.example.orderservice.clientfeign;



import org.example.orderservice.dtos.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PRODUCT-SERVICE", url = "http://localhost:8080/product")
public interface ProductFeign {

    @GetMapping("/getbyId/{id}")
    ProductResponse getProductById(@PathVariable("id") Long id);
}
