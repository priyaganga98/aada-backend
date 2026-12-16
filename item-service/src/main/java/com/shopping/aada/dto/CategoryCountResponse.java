package com.shopping.aada.dto;

import java.util.List;

public record CategoryCountResponse(Long categoryId, String categoryName, List<SubCategoryCountResponse> subCategory) {

}
