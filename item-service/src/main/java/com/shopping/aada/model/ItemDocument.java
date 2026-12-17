package com.shopping.aada.model;

import java.math.BigDecimal;

import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import org.springframework.data.annotation.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(indexName = "item_document")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ItemDocument {
	
	@Id
	private Long itemId;
	
	@Field(type = FieldType.Text)
	private String itemName;
	
	@Field(type = FieldType.Text)
	private String itemDescription;
	
	@Field(type = FieldType.Double, index = false)
	private BigDecimal priceInINR;
	
	@Field(type = FieldType.Double, index = false)
	private BigDecimal priceInAED;
	
	@Field(type = FieldType.Long)
	private Long categoryId;
	
	@Field(type = FieldType.Keyword, index = false)
	private String categoryType;
	
	@Field(type = FieldType.Long)
	private Long subCategoryId;
	
	@Field(type = FieldType.Keyword, index = false)
	private String subCategoryType;
	
	@Field(type = FieldType.Keyword, index = false)
	private String imageUrl;
	
	@Field(type = FieldType.Integer, index = false)
	private Integer quantity;

}