package com.shopping.aada.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.aada.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

}
