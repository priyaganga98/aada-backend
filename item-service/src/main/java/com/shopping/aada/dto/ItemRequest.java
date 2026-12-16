package com.shopping.aada.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ItemRequest(
		@NotBlank(message = "Item Name is required") @Size(max = 150, message = "Item Name length cannot be more than 150 characters") String itemName,

		@NotBlank(message = "Item Description is required") @Size(max = 250, message = "Item Description cannot be more than 250 characters") String itemDescription,

		@NotNull(message = "Price in INR is mandatory") @Positive(message = "Price in INR must be greater that 0") BigDecimal priceInINR,

		@NotNull(message = "Price in AED is mandatory") @Positive(message = "Price in AED must be greater that 0") BigDecimal priceInAED,

		@NotNull(message = "You must enter a category and subcategory") Long subCategoryId,

		@NotBlank(message = "You must provide an url for the image") String imageUrl,

		@NotNull(message = "You must specify a character") @Positive(message = "Stock cannot be negative value") Integer quantity

) {

}