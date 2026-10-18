package org.example.productservice.controllers;


import lombok.AllArgsConstructor;
import org.example.productservice.dtos.ProductRequest;
import org.example.productservice.dtos.ProductResponse;
import org.example.productservice.models.Product;
import org.example.productservice.service.ProductService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/product")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;


    @PostMapping(
            value = "/addProduct/{categoryId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ProductResponse> createProduct(
            @PathVariable Long categoryId,
            @ModelAttribute ProductRequest request
    ) throws IOException {

        Product product = productService.createProduct(
                categoryId,
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getReference(),
                request.getQuantite(),
                request.getImage()
        );

        return ResponseEntity.ok(ProductResponse.fromEntity(product));
    }




    @GetMapping("/getProduct")
    public List<Product> getProduct() {
        return productService.allProducts();
    }

    @GetMapping("/getbyId/{id}")
    public Product getByProduct(@PathVariable Long id) {
        return productService.productById(id);
    }

    @PutMapping("/updateProduct/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody ProductRequest product) {
        return productService.updateproduct(id, product);
    }

//    @DeleteMapping("/deletProduct/{id}")
//    public void deleteProduct(@PathVariable Long id) {
//        productService.deleteproduct(id);
//    }

    @DeleteMapping("/deleteProduct/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteproduct(id);
    }
}
