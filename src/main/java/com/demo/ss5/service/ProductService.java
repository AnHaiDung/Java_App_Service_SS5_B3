package com.demo.ss5.service;

import com.demo.ss5.model.entity.Product;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ProductService {
    Page<Product> getAllProducts(Integer page, Integer size);
    Product getProductById(Long proId);
    Product insertProduct(Product product);
    Product updateProduct(Long proId, Product productDetails);
    Product updatePartialProduct(Long proId, Product productDetails);
    boolean deleteProduct(Long proId);
}
