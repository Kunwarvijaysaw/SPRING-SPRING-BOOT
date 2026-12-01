package com.kvs.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kvs.main.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
