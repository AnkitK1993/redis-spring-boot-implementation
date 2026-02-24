package com.ankit.redisSpringImplementation.repository;

import com.ankit.redisSpringImplementation.entity.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Slf4j
public class ProductRepository {

    public static final String PRODUCT = "Product";

    @Autowired
    private RedisTemplate redisTemplate;

    public Product save(Product product) {
        log.info("Saving product with id {}", product.getId());
        redisTemplate.opsForHash().put(PRODUCT, product.getId(), product);
        return product;
    }

    public List<Product> findAll() {
        log.info("Find All Products DB called");
        return redisTemplate.opsForHash().values(PRODUCT);
    }

    public Product findById(int id) {
        log.info("Find Product by ID called");
        return (Product) redisTemplate.opsForHash().get(PRODUCT, id);
    }

    public String delete(int id) {
        redisTemplate.opsForHash().delete(PRODUCT, id);
        return "Deleted Product with id: " + id;
    }

    public String deleteAll() {
        redisTemplate.getConnectionFactory().getConnection().flushAll();
        return "Deleted All Products DB called";
    }
}
