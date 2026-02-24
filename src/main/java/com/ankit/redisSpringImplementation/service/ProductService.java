package com.ankit.redisSpringImplementation.service;

import com.ankit.redisSpringImplementation.entity.Product;
import com.ankit.redisSpringImplementation.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    public Product findProductById(int id) {
        return productRepository.findById(id);
    }

    public String deleteProductById(int id) {
        return productRepository.delete(id);
    }

    public String deleteAllProducts() {
        return productRepository.deleteAll();
    }
}
