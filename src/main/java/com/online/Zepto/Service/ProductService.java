package com.online.Zepto.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;

import com.online.Zepto.Entity.Product;
import com.online.Zepto.Exception.DuplicateProductException;
import com.online.Zepto.Exception.ProductNotFoundException;
import com.online.Zepto.Repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	 private ProductRepository productRepo;
	
	public Product createProduct( Product product) {
		
		if(productRepo.findByName(product.getName()).isPresent()) {
			throw new DuplicateProductException(
					"Product by the name "+product.getName()+" is already avlaible");
		}
		
		return productRepo.save(product);
	}
	

	public Product getProduct(int id) {
		
		return productRepo.findById(id)
				.orElseThrow(() -> new ProductNotFoundException(
						"Product id "+id+" is not found"));
	}
	
	
	public String deleteProduct(int id) {

        if (!productRepo.existsById(id)) {
            throw new ProductNotFoundException("Product not found");
        }

        productRepo.deleteById(id);
        return "Deleted!";
    }

    public Product updateProduct(int id, Product product) {

        Product existing = productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());

        return productRepo.save(existing);
    }
}
