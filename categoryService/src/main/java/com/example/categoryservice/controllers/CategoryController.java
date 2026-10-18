package com.example.categoryservice.controllers;


import com.example.categoryservice.dtos.request.CategoryRequest;
import com.example.categoryservice.dtos.responce.CategoryResponse;
import com.example.categoryservice.models.Category;
import com.example.categoryservice.service.imple.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

//    @PostMapping("/save")
//    public Category create(@RequestBody Category category) {
//        return categoryService.create(category);
//    }

    @PostMapping("/save/{subcategoryId}")
    public CategoryResponse addCategory(
            @PathVariable Long subcategoryId,
            @RequestBody CategoryRequest categoryRequest) {

        return categoryService.createCategory(subcategoryId, categoryRequest);
    }

    @GetMapping("/all")
    public List<CategoryResponse> AllCategory() {
        return categoryService.allCategory();
    }

    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id) {
        return categoryService.categoryById(id);
    }


    @PutMapping("/update/{id}")
    public CategoryResponse updatecategory(@RequestBody CategoryRequest categoryRequest, @PathVariable Long id) {
        return categoryService.updatecategory(categoryRequest, id);
    }

    @DeleteMapping("/delete/{id}")
    public HashMap<String, String> deletecategory(@PathVariable Long id) {
        return categoryService.deletecategory(id);
    }

    @GetMapping("/exists/{id}")
    public boolean categoryExists(@PathVariable Long id) {
        return categoryService.categoryExists(id);
    }

}
