package com.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.app.model.Product;

public interface ProductRepository extends MongoRepository<Product, String> {

}
