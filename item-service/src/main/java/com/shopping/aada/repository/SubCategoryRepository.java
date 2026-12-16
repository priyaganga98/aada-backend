package com.shopping.aada.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.aada.model.SubCategory;

public interface SubCategoryRepository extends JpaRepository<com.shopping.aada.model.SubCategory, Long>{

	List<SubCategory> findByCategory_CategoryId(Long categoryId);
	
}
