package com.online.Zepto.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.online.Zepto.Entity.Product;
import com.online.Zepto.Service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	@PostMapping("/add-product")
	public Product addProduct(@RequestBody Product product) {
		
		return productService.createProduct(product);
	}
	
	@GetMapping("/get-product/{id}")
	public Product getById(@PathVariable int id) {
	    return productService.getProduct(id);
	}
	
	@DeleteMapping("/delete-product/{id}")
	public String deleteProduct(@PathVariable int id) {
	    return productService.deleteProduct(id);
	}

}
