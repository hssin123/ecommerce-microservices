package com.example.subcategoryservice.service;




import com.example.subcategoryservice.dtos.request.SubCategoryRequest;
import com.example.subcategoryservice.dtos.responce.SubCategoryResponse;



import java.util.HashMap;
import java.util.List;

public interface SubCategoryService {



    SubCategoryResponse createsubcategory(SubCategoryRequest subcategory);
    List<SubCategoryResponse> allSubCategory();
    SubCategoryResponse subcategoryById(Long id);
    SubCategoryResponse updatesubcategory(Long id ,SubCategoryRequest subcategoryRequest);
    HashMap<String, String> deletesubcategory(Long id);
    boolean subcategoryExists(Long id);



}
