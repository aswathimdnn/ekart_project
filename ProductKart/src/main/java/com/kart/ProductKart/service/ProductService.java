package com.kart.ProductKart.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.kart.ProductKart.model.Products;
@Service
public class ProductService {
	
	//the in-memory database using ArraList
	private List<Products>productList=new ArrayList<>();
	
	//retrieve all the Added product
	public Products addProduct(Products product) {
		productList.add(product);
		return product;
	}
	
	//Add product items and return added Product
	public List<Products> getAllProducts(){
		return productList;
	}
	
	//retrieve single product by its id.
	public Optional<Products> getProductById(Integer id) {
		return productList.stream()
				.filter(prod->prod.getProdId().equals(id))
				.findFirst();
	}
}
