package com.shopping.aada.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.aada.dto.CategoryCountResponse;
import com.shopping.aada.dto.ItemPatchRequest;
import com.shopping.aada.dto.ItemRequest;
import com.shopping.aada.dto.ItemResponse;
import com.shopping.aada.dto.ReindexResponse;
import com.shopping.aada.service.ItemService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/items")
@AllArgsConstructor
public class ItemController {

	private final ItemService itemService;

	@GetMapping
	public ResponseEntity<List<ItemResponse>> getAllItems() {
		return ResponseEntity.ok(itemService.findAllItems());
	}

	@GetMapping("/{itemId}")
	public ResponseEntity<ItemResponse> findByItemId(@PathVariable Long itemId) {
		return ResponseEntity.ok(itemService.findItemById(itemId));
	}

	@GetMapping("/categories/{categoryId}/subcategories/{subcategoryId}")
	public ResponseEntity<Page<ItemResponse>> getItemsByCategorySubCategory(@PathVariable Long categoryId,
			@PathVariable Long subcategoryId, @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
		return ResponseEntity.ok(itemService.findItemByCategoryAndSubCategory(categoryId, subcategoryId, pageable));
	}

	@GetMapping("/categoryCount")
	public List<CategoryCountResponse> findNestedCount() {
		return itemService.findAllCount();
	}

	@PostMapping
	public ResponseEntity<ItemResponse> createItem(@Valid @RequestBody ItemRequest itemRequest) {
		return ResponseEntity.ok(itemService.createItem(itemRequest));
	}

	@PatchMapping("/{itemId}")
	public ResponseEntity<ItemResponse> updateItem(@PathVariable Long itemId,
			@Valid @RequestBody ItemPatchRequest itemPatchRequest) {
		return ResponseEntity.ok(itemService.updateItem(itemId, itemPatchRequest));
	}

	@GetMapping("/searchItem")
	public ResponseEntity<List<ItemResponse>> searchItem(@RequestParam String keyWord, @RequestParam Long categoryId,
			@RequestParam Long subCategoryId) {
		return ResponseEntity.ok(itemService.searchItem(keyWord, categoryId, subCategoryId));
	}
	
	@PostMapping("/updateIndex")
	public ResponseEntity<ReindexResponse> updateIndex(){
		return ResponseEntity.ok(itemService.updateIndex());
	}

}
