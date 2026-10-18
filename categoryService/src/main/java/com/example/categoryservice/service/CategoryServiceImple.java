package com.example.categoryservice.service;


import com.example.categoryservice.dtos.request.CategoryRequest;
import com.example.categoryservice.dtos.responce.CategoryResponse;
import com.example.categoryservice.dtos.responce.SubCategoryResponse;
import com.example.categoryservice.feign.SubCategoryFeignClient;
import com.example.categoryservice.models.Category;
import com.example.categoryservice.repository.CategoryRepository;
import com.example.categoryservice.service.imple.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class CategoryServiceImple implements CategoryService {



    private final CategoryRepository categoryRepository;

    @Autowired
    private SubCategoryFeignClient subcategoryFeignClient;


//    @Override
//    public Category create(Category category) {
//        return categoryRepository.save(category);
//    }

    @Override
    public CategoryResponse createCategory(Long subcategoryId,CategoryRequest request) {


        SubCategoryResponse subcategory = subcategoryFeignClient.getSubCategoryById(subcategoryId);
        if (subcategory == null) {
            throw new RuntimeException("SubCategory not found with id : " + subcategoryId);
        }

        Category category = new Category();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setSubcategoryId(subcategoryId);

        Category saved = categoryRepository.save(category);
        return CategoryResponse.fromEntity(saved);
    }


    @Override
    public List<CategoryResponse> allCategory() {
        return categoryRepository.findAll().stream()
                .map(CategoryResponse::fromEntity)
                .collect(Collectors.toList());

    }

    @Override
    public Category categoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);

    }

    @Override
    public CategoryResponse updatecategory(CategoryRequest categoryRequest, Long id) {

        Category category= categoryRepository.findById(id).orElseThrow(()->
                new RuntimeException("Category not found with this id:" +id));
        if (category != null) {
            Category c = CategoryResponse.toEntity(categoryRequest);
            c.setId(id);
            c.setName(c.getName() == null ? category.getName() : c.getName());
            Category savedcategory = categoryRepository.save(c);
            return CategoryResponse.fromEntity(savedcategory);
        }else{
            return null;
        }

    }

    @Override
    public HashMap<String, String> deletecategory(Long id) {

        HashMap message =new HashMap<>();
        Category c = categoryRepository.findById(id).orElse(null);
        if (c != null) {
            try {
                categoryRepository.deleteById(id);
                message.put("message", "Category deleted successfully");
            }catch (Exception a){
                message.put("message", a.getMessage());
            }
        }else{
            message.put("message", "Category not found: " +id);
        }
        return message;

    }

    @Override
    public boolean categoryExists(Long id) {
        return categoryRepository.existsById(id);
    }
}
