package org.example.productservice.dtos;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {


        private String name;
        private String description;

        @NotNull(message = "Price cannot be null")
        private Double price;

        private String reference;
        private int quantite;

        private MultipartFile image;





}
