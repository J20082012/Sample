package com.swaphub.service;

import com.swaphub.model.Product;
import com.swaphub.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<Product> findAll() { return productRepository.findAll(); }
    public Product save(Product p) { return productRepository.save(p); }
}
