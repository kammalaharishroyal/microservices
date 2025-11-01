package com.app.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.ProductRequest;
import com.app.dto.ProductResponse;
import com.app.model.Product;
import com.app.repository.ProductRepository;


@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	public void createProduct(ProductRequest productRequest) {
		Product product=buildProductObject(productRequest);
		productRepository.save(product);

		
	}
	public List<ProductResponse> getAllProducts() {
		List<Product> products = productRepository.findAll();
		List<ProductResponse> productsRepsonce=mapProductResponse(products);
		return productsRepsonce;
		
	}
	private Product buildProductObject(ProductRequest productRequest) {
		Product product=new Product();
		product.setName( productRequest.getName());
		product.setDescription(productRequest.getDescription());
		product.setPrice(product.getPrice());
		return product;
	}
	private List<ProductResponse> mapProductResponse(List<Product> products) {
		List<ProductResponse> response=new ArrayList<>();
		for(Product product:products) {
			ProductResponse obj=new ProductResponse();
			obj.setId(product.getId());
			obj.setName( product.getName());
			obj.setDescription(product.getDescription());
			obj.setPrice(product.getPrice());
			response.add(obj);
		}
		
		return response;
	}

}
