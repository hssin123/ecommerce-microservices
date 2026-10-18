package com.example.subcategoryservice.controller;



import com.example.subcategoryservice.dtos.request.SubCategoryRequest;
import com.example.subcategoryservice.dtos.responce.SubCategoryResponse;
import com.example.subcategoryservice.service.SubCategoryService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/subcategories")
@CrossOrigin(origins = "*")
public class SubCategoryController {


    private final SubCategoryService subcategoryService;



    @PostMapping("/save")
    public SubCategoryResponse addSubCategory(@RequestBody SubCategoryRequest subcategoryRequest) {
        return subcategoryService.createsubcategory(subcategoryRequest);
    }


    @GetMapping("/all")
    public List<SubCategoryResponse> AllSubCategory() {
        return subcategoryService.allSubCategory();
    }

    @GetMapping("/getone/{id}")
    public SubCategoryResponse subcategorybyid(@PathVariable Long id) {
        return subcategoryService.subcategoryById(id);
    }

    @PutMapping("/update/{id}")
    public SubCategoryResponse updatesubcategory(@PathVariable Long id, @RequestBody SubCategoryRequest subcategoryRequest) {
        return subcategoryService.updatesubcategory(id ,subcategoryRequest);
    }

    @DeleteMapping("/delete/{id}")
    public HashMap<String, String> deletesubcategory(@PathVariable Long id) {
        return subcategoryService.deletesubcategory(id);
    }


    @GetMapping("/exists/{id}")
    public boolean subcategoryExists(@PathVariable Long id) {
        return subcategoryService.subcategoryExists(id);
    }

}
