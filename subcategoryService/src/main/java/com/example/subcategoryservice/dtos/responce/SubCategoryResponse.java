package com.example.subcategoryservice.dtos.responce;

import com.example.subcategoryservice.dtos.request.SubCategoryRequest;
import com.example.subcategoryservice.models.SubCategory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.BeanUtils;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubCategoryResponse {

    private Long id;
    private String name;
    private String description;
     // <-- ajouté pour inclure l'id de la catégorie

    // Mapper Entity -> Response
    public static SubCategoryResponse fromEntity(SubCategory subcategory) {
        SubCategoryResponse subCategoryResponse = new SubCategoryResponse();
        BeanUtils.copyProperties(subcategory, subCategoryResponse);
        return subCategoryResponse;
    }

    // Mapper Request -> Entity
    public static SubCategory toEntity(SubCategoryRequest subcategoryRequest) {
        SubCategory s = new SubCategory();
        BeanUtils.copyProperties(subcategoryRequest, s);
        return s;
    }
}

