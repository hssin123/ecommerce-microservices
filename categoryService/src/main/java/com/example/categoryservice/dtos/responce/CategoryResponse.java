package com.example.categoryservice.dtos.responce;


import com.example.categoryservice.dtos.request.CategoryRequest;
import com.example.categoryservice.models.Category;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.BeanUtils;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class CategoryResponse {

    private Long id;
    private String name;
    private String description;
    private Long subcategoryId;


    public static CategoryResponse fromEntity(Category category) {
        CategoryResponse CategoryResponse = new CategoryResponse();
        BeanUtils.copyProperties(category, CategoryResponse);

        CategoryResponse.setSubcategoryId(category.getSubcategoryId());
        return CategoryResponse;
    }

    public static Category toEntity(CategoryRequest categoryRequest) {
        Category s = new Category();
        BeanUtils.copyProperties(categoryRequest, s);
        return s;
    }
}
