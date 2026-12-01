package com.kvs.main.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long Pid;
	String name;
	Double price;
	public Long getPid() {
		return Pid;
	}
	public void setPid(Long pid) {
		Pid = pid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [Pid=" + Pid + ", name=" + name + ", price=" + price + "]";
	}
	public Product(Long pid, String name, Double price) {
		super();
		Pid = pid;
		this.name = name;
		this.price = price;
	}
	public Product() {
		super();
	}
	
	
	

}
