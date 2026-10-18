package com.example.categoryservice.service.imple;



import com.example.categoryservice.dtos.request.CategoryRequest;
import com.example.categoryservice.dtos.responce.CategoryResponse;
import com.example.categoryservice.models.Category;

import java.util.HashMap;
import java.util.List;

public interface CategoryService {

//    Category create(Category category);
    CategoryResponse createCategory(Long subcategoryId,CategoryRequest request);
    List<CategoryResponse> allCategory();
    Category categoryById(Long id);
    CategoryResponse updatecategory(CategoryRequest categoryRequest, Long id);
    HashMap<String, String> deletecategory(Long id);
    boolean categoryExists(Long id);

}
