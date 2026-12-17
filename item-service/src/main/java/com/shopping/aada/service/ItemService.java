package com.shopping.aada.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shopping.aada.dto.CategoryCountResponse;
import com.shopping.aada.dto.ItemPatchRequest;
import com.shopping.aada.dto.ItemRequest;
import com.shopping.aada.dto.ItemResponse;
import com.shopping.aada.dto.ReindexResponse;
import com.shopping.aada.dto.SubCategoryCountResponse;
import com.shopping.aada.model.Category;
import com.shopping.aada.model.Item;
import com.shopping.aada.model.ItemDocument;
import com.shopping.aada.model.SubCategory;
import com.shopping.aada.repository.CategoryRepository;
import com.shopping.aada.repository.ItemRepository;
import com.shopping.aada.repository.ItemSearchRepository;
import com.shopping.aada.repository.SubCategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ItemService {

	private final ItemRepository itemRepository;
	private final CategoryRepository categoryRepository;
	private final SubCategoryRepository subCategoryRepository;
	private final ItemSearchRepository itemSearchRepository;

	public List<ItemResponse> findAllItems() {
		return itemRepository.findAll().stream().map(item -> mapToItemResponse(item)).toList();
	}

	public ItemResponse findItemById(Long itemId) {
		return itemRepository.findById(itemId).map(item -> mapToItemResponse(item))
				.orElseThrow(() -> new RuntimeException("Item not found"));
	}

	private ItemResponse mapToItemResponse(Item item) {
		return new ItemResponse(item.getItemId(), item.getItemName(), item.getItemDescription(), item.getPriceInINR(),
				item.getPriceInAED(), item.getSubCategory().getCategory().getCategoryType(),
				item.getSubCategory().getSubCategoryType(), item.getImageUrl(), item.getQuantity());
	}

	public Page<ItemResponse> findItemByCategoryAndSubCategory(Long categoryId, Long subCategoryId, Pageable pageable) {
		return itemRepository
				.findBySubCategory_Category_CategoryIdAndSubCategory_SubCategoryId(categoryId, subCategoryId, pageable)
				.map(item -> mapToItemResponse(item));
	}

	public List<CategoryCountResponse> findAllCount() {
		return categoryRepository.findAllByOrderByCategoryTypeAsc().stream().map(category -> findNestedCount(category))
				.toList();
	}

	private CategoryCountResponse findNestedCount(Category category) {
		List<SubCategoryCountResponse> subCategoryCount = subCategoryRepository
				.findByCategory_CategoryId(category.getCategoryId()).stream()
				.map(subCategory -> new SubCategoryCountResponse(subCategory.getSubCategoryId(),
						subCategory.getSubCategoryType(),
						itemRepository.countBySubCategory_SubCategoryId(subCategory.getSubCategoryId())))
				.toList();

		return new CategoryCountResponse(category.getCategoryId(), category.getCategoryType(), subCategoryCount);
	}

	public ItemResponse createItem(ItemRequest itemRequest) {
		SubCategory subCategory = subCategoryRepository.findById(itemRequest.subCategoryId())
				.orElseThrow(() -> new RuntimeException("No matching subcategory"));

		Item item = new Item();
		item.setItemName(itemRequest.itemName());
		item.setItemDescription(item.getItemDescription());
		item.setPriceInINR(itemRequest.priceInINR());
		item.setPriceInAED(itemRequest.priceInAED());
		item.setImageUrl(itemRequest.imageUrl());
		item.setSubCategory(subCategory);
		item.setQuantity(itemRequest.quantity());
		Item savedItem = itemRepository.save(item);
		updateItemIndex(item);
		return mapToItemResponse(savedItem);
	}

	public ItemResponse updateItem(Long itemId, ItemPatchRequest itemPatchRequest) {
		Item item = itemRepository.findById(itemId).orElseThrow(() -> new RuntimeException("Item not found"));

		if (itemPatchRequest.itemName() != null && !itemPatchRequest.itemName().isBlank()) {
			item.setItemName(itemPatchRequest.itemName());
		}
		if (itemPatchRequest.itemDescription() != null && !itemPatchRequest.itemDescription().isBlank()) {
			item.setItemDescription(itemPatchRequest.itemDescription());
		}
		if (itemPatchRequest.priceInINR() != null) {
			item.setPriceInINR(itemPatchRequest.priceInINR());
		}
		if (itemPatchRequest.priceInAED() != null) {
			item.setPriceInAED(itemPatchRequest.priceInAED());
		}
		if (itemPatchRequest.imageUrl() != null && !itemPatchRequest.imageUrl().isBlank()) {
			item.setImageUrl(itemPatchRequest.imageUrl());
		}
		if (itemPatchRequest.subCategoryId() != null) {
			SubCategory subCategory = subCategoryRepository.findById(itemPatchRequest.subCategoryId())
					.orElseThrow(() -> new RuntimeException("No matching subcategory"));
			item.setSubCategory(subCategory);
		}
		if (itemPatchRequest.quantity() != null) {
			item.setQuantity(itemPatchRequest.quantity());
		}

		Item savedItem = itemRepository.save(item);
		updateItemIndex(item);
		return mapToItemResponse(savedItem);
	}

	public List<ItemResponse> searchItem(String keyWord, Long categoryId, Long subCategoryId) {
		if (keyWord == null || keyWord.isBlank()) {
			return List.of();
		}
		return itemSearchRepository.searchItem(keyWord, categoryId, subCategoryId).stream()
				.map(item -> new ItemResponse(item.getItemId(), item.getItemName(), item.getItemDescription(),
						item.getPriceInINR(), item.getPriceInAED(), item.getCategoryType(), item.getSubCategoryType(),
						item.getImageUrl(), item.getQuantity()))
				.toList();
	}

	public ReindexResponse updateIndex() {
		List<Item> item = itemRepository.findAll();
		List<ItemDocument> itemDocument = item.stream().map(i -> mapToItemDocument(i)).toList();
		itemSearchRepository.saveAll(itemDocument);
		return new ReindexResponse("Index updated", itemDocument.size());
	}
	
	public void updateItemIndex(Item item) {
		ItemDocument itemDocument = mapToItemDocument(item);
		itemSearchRepository.save(itemDocument);
	}

	private ItemDocument mapToItemDocument(Item item) {
		return new ItemDocument(item.getItemId(), item.getItemName(), item.getItemDescription(), item.getPriceInINR(),
				item.getPriceInAED(), item.getSubCategory().getCategory().getCategoryId(),
				item.getSubCategory().getCategory().getCategoryType(), item.getSubCategory().getSubCategoryId(),
				item.getSubCategory().getSubCategoryType(), item.getImageUrl(), item.getQuantity());
	}

}
