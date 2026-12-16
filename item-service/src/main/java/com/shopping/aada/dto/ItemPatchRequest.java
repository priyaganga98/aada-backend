package com.shopping.aada.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ItemPatchRequest(
		@Size(max = 150, message = "Item Name length cannot be more than 150 characters") String itemName,

		@Size(max = 250, message = "Item Description cannot be more than 250 characters") String itemDescription,

		@Positive(message = "Price in INR must be greater that 0") BigDecimal priceInINR,

		@Positive(message = "Price in AED must be greater that 0") BigDecimal priceInAED,

		Long subCategoryId,

		String imageUrl,

		@PositiveOrZero(message = "Stock cannot be negative value") Integer quantity

) {

}