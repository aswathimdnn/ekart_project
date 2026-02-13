package com.kart.ProductKart.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kart.ProductKart.model.Products;
import com.kart.ProductKart.service.ProductService;

@RestController
@RequestMapping("/ekart")	//base path for all the endpoints in this controller.
public class ProductController {
	
	//annotation based dependency injection of productService.
	@Autowired
	public ProductService service;
	
	//1.upload the Product 
	@PostMapping("/products")
	public Products addProducts(@RequestBody Products products) {
		return service.addProduct(products);
	}
	
	//2.retrieve the products
	@GetMapping("/products")
	public List<Products>  getAllProducts(){
		return service.getAllProducts(); 
	}
	
	//3.retrieve the product by its id
	@GetMapping("/products/{prodId}")
	public Optional<Products> getProductById(@PathVariable int prodId) {
		return service.getProductById(prodId);
	}
	
}
