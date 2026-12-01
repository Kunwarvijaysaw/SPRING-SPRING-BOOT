package com.kvs.main.dto;

import org.springframework.stereotype.Component;

@Component
public class ProductDto {

	Integer pname;
	Double price;
	public Integer getPname() {
		return pname;
	}
	public void setPname(Integer pname) {
		this.pname = pname;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "ProductDto [pname=" + pname + ", price=" + price + "]";
	}
	public ProductDto() {
		super();
	}
	
	
}
