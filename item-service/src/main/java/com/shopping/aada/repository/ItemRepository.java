package com.shopping.aada.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.aada.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

	List<Item> findBySubCategory_SubCategoryId(Long subCategoryId);

	Page<Item> findBySubCategory_Category_CategoryIdAndSubCategory_SubCategoryId(Long categoryId, Long subCategoryId,
			Pageable pageable);
	
	long countBySubCategory_SubCategoryId(Long subCategoryId);

}
