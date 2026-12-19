package org.example.springaiagentdemo.service;

import org.example.springaiagentdemo.dto.ProductDTO;
import org.example.springaiagentdemo.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private static final Logger log =
            LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductDTO getProduct(String productId) {

        log.info("[Product-Service] 开始查询商品: {}", productId);

        ProductDTO result = productRepository.findByProductId(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException("商品不存在: " + productId));

        log.info("[Product-Service] 商品查询成功: {}", productId);

        return result;
    }
}