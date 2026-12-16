package com.shopping.aada.dto;

import java.math.BigDecimal;

public record ItemResponse(Long itemId, String itemName, String itemDescription, BigDecimal priceInINR,
		BigDecimal priceInAED, String category, String subCategory, String imageUrl, Integer quantity) {

}
