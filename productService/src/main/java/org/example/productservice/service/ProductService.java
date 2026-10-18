package org.example.productservice.service;
import org.example.productservice.dtos.ProductRequest;
import org.example.productservice.models.Product;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductService {


    Product createProduct(Long categoryId, String name, String description, Double price, String reference, int quantite, MultipartFile image) throws IOException ;
    List<Product> allProducts();
    Product productById(Long id);
    Product updateproduct(Long id, ProductRequest productRequest);
    void deleteproduct(Long id);
}
