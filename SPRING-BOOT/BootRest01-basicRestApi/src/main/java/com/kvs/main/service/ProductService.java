package com.kvs.main.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kvs.main.dto.ProductDto;
import com.kvs.main.entity.Product;
import com.kvs.main.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	
	public String saveTheProduct(Product product) {
		Product save = productRepository.save(product);
		return save.getPid()+"product is saved";
	}
	public String getProductById(Long productDto) {
		
		Optional<Product> product = productRepository.findById(productDto);
		return "product is "+product.getClass();
		
	} 
	
	public List<Product> getAllProduct(){
		return productRepository.findAll();
	}
	
	public Product updateStudent(Long id,Product product) {
		Product existingProduct = productRepository.findById(id).orElse(product);
		if(existingProduct!=null) {
			existingProduct.setName(product.getName());
			return productRepository.save(existingProduct);
		}
		return null;
	}
	
	
	public Boolean deleteStudent(Long id) {
		if(!productRepository.existsById(id))
		{
			return false;
		}
		productRepository.deleteById(id);
		return true;
	}
	
	
}
