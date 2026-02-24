package com.ankit.redisSpringImplementation.controller;

import com.ankit.redisSpringImplementation.entity.Product;
import com.ankit.redisSpringImplementation.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    @CachePut(value = "Product", key = "#result.id")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @GetMapping("/{id}")
    @Cacheable(value = "Product", key = "#id")
    public Product findProductById(@PathVariable int id) {
        return productService.findProductById(id);
    }

    @DeleteMapping("/{id}")
    @CacheEvict(value = "Product", key = "#id")
    public String deleteProductById(@PathVariable int id) {
        return productService.deleteProductById(id);
    }

    @DeleteMapping
    @CacheEvict(value = "Product")
    public String deleteAllProducts() {
        return productService.deleteAllProducts();
    }
}
