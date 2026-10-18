package com.example.subcategoryservice.dtos.request;



import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class SubCategoryRequest {

    private Long id;
    private String name;
    private String description;



}
