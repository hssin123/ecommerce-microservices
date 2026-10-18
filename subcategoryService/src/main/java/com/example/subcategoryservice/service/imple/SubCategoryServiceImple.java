package com.example.subcategoryservice.service.imple;



import com.example.subcategoryservice.dtos.request.SubCategoryRequest;
import com.example.subcategoryservice.dtos.responce.SubCategoryResponse;
import com.example.subcategoryservice.models.SubCategory;
import com.example.subcategoryservice.repository.SubCategoryRepository;
import com.example.subcategoryservice.service.SubCategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class SubCategoryServiceImple implements SubCategoryService {



    private final SubCategoryRepository subcategoryRepository;



    @Override
    public SubCategoryResponse createsubcategory(SubCategoryRequest subcategory) {
        SubCategory c =SubCategoryResponse.toEntity(subcategory);
        SubCategory savedsubcategory= subcategoryRepository.save(c);
        return SubCategoryResponse.fromEntity(savedsubcategory);
    }

    @Override
    public List<SubCategoryResponse> allSubCategory() {
        return subcategoryRepository.findAll().stream()
                .map(SubCategoryResponse::fromEntity)
                .collect(Collectors.toList());

    }

    @Override
    public SubCategoryResponse subcategoryById(Long id) {

        return subcategoryRepository.findById(id)
                .map(SubCategoryResponse::fromEntity)
                .orElseThrow(() ->new RuntimeException("SubCategory not found with this id:" +id));

    }

    @Override
    public SubCategoryResponse updatesubcategory(Long id, SubCategoryRequest subcategoryRequest) {

        SubCategory subcategory= subcategoryRepository.findById(id).orElseThrow(()->
                new RuntimeException("SubCategory not found with this id:" +id));
        if (subcategory != null) {
            SubCategory c = SubCategoryResponse.toEntity(subcategoryRequest);
            c.setId(id);
            c.setName(c.getName() == null ? subcategory.getName() : c.getName());
            SubCategory savedsubcategory = subcategoryRepository.save(c);
            return SubCategoryResponse.fromEntity(savedsubcategory);
        }else{
            return null;
        }

    }

    @Override
    public HashMap<String, String> deletesubcategory(Long id) {

        HashMap message =new HashMap<>();
        SubCategory c = subcategoryRepository.findById(id).orElse(null);
        if (c != null) {
            try {
                subcategoryRepository.deleteById(id);
                message.put("message", "SubCategory deleted successfully");
            }catch (Exception a){
                message.put("message", a.getMessage());
            }
        }else{
            message.put("message", "SubCategory not found: " +id);
        }
        return message;

    }

    @Override
    public boolean subcategoryExists(Long id) {
        return subcategoryRepository.existsById(id);
    }


}

