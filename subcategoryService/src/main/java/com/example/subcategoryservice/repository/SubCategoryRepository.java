package com.example.subcategoryservice.repository;



import com.example.subcategoryservice.models.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubCategoryRepository extends JpaRepository<SubCategory, Long> {
}
