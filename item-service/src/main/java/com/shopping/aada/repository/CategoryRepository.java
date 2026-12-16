package com.shopping.aada.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.aada.model.Category;

public interface CategoryRepository extends JpaRepository<com.shopping.aada.model.Category, Long>{

	List<Category> findAllByOrderByCategoryTypeAsc();
	
}
