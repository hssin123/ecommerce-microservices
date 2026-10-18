package org.example.productservice.service.impl;



import lombok.AllArgsConstructor;
import org.example.productservice.dtos.CategoryResponse;
import org.example.productservice.dtos.ProductRequest;

import org.example.productservice.feign.CategoryFeignClient;
import org.example.productservice.models.Product;
import org.example.productservice.repository.ProductRepository;
import org.example.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;



@Service
@AllArgsConstructor
public class ProductServiceImple implements ProductService {

    private final ProductRepository productRepository;
    private final StorageServiceImpl storageService;
    @Autowired
    private CategoryFeignClient categoryFeignClient;


    @Override
    public Product createProduct(
            Long categoryId,
            String name,
            String description,
            Double price,
            String reference,
            int quantite,
            MultipartFile image
    ) throws IOException {

        CategoryResponse category = categoryFeignClient.getCategoryById(categoryId);
        if (category == null) {
            throw new RuntimeException("Category not found");
        }

        if (image == null || image.isEmpty()) {
            throw new RuntimeException("Image is required");
        }

        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setReference(reference);
        product.setQuantite(quantite);
        product.setCategoryId(categoryId);

        String storedFileName = storageService.store(image);
        product.setPhoto(storedFileName);

        return productRepository.save(product);
    }


    @Override
    public List<Product> allProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product productById(Long id) {
        return productRepository.findById(id).get();
    }

    @Override
    public Product updateproduct(Long id, ProductRequest productRequest) {
        Product product = productRepository.findById(id).get();
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setReference(productRequest.getReference());
        product.setQuantite(productRequest.getQuantite());
        product.setName(productRequest.getName());

        return productRepository.save(product);
    }

    @Override
    public void deleteproduct(Long id) {
        productRepository.deleteById(id);

    }
}
