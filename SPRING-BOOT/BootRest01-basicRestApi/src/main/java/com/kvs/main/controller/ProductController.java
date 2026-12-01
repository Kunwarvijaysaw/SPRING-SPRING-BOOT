package com.kvs.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kvs.main.entity.Product;
import com.kvs.main.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	
	
	@Autowired
	private ProductService productService;
	@GetMapping("/{id}")
	public String getProducts(Long productDto) {
		return productService.getProductById(productDto);
		
	}
	
	
	
	@PostMapping
	public List<Product> createProduct(@RequestBody Product product) {
		 List<Product> allProduct = productService.getAllProduct();
		 return allProduct;
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteByid(@PathVariable Long id){
		Boolean deleteStudent = productService.deleteStudent(id);
		if(!deleteStudent) {
			return ResponseEntity.notFound().build();
		}
		else {
			return ResponseEntity.noContent().build();
		}
	}
	
	@PutMapping("/id")
	public ResponseEntity<Product> upadteByProduct(@PathVariable Long id,@RequestBody Product product){
		Product updateStudent = productService.updateStudent(id, product);
		if(updateStudent==null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(updateStudent);
	}

}
