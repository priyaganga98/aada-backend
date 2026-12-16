package com.shopping.aada.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "items")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Item {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long itemId;

	@Column(nullable = false)
	private String itemName;

	@Column(columnDefinition = "TEXT")
	private String itemDescription;

	@Column(nullable = false)
	private BigDecimal priceInINR;

	@Column(nullable = false)
	private BigDecimal priceInAED;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "subcategory_id", nullable = false)
	private SubCategory subCategory;

	@Column(length = 500)
	private String imageUrl;

	@Column(nullable = false)
	private Integer quantity;
	
	@Column(nullable = false)
	@CreationTimestamp
	private Timestamp createdAt;
}
