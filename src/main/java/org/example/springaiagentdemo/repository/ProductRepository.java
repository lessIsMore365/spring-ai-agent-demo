package org.example.springaiagentdemo.repository;

import org.example.springaiagentdemo.dto.ProductDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {

    private static final Logger log =
            LoggerFactory.getLogger(ProductRepository.class);

    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<ProductDTO> findByProductId(String productId) {

        long start = System.nanoTime();

        log.info("[Product-Repository] 开始执行商品查询 SQL，productId={}",
                productId);

        String sql = """
                SELECT product_id, product_name, model, price
                FROM biz_product
                WHERE product_id = ?
                """;

        try {
            List<ProductDTO> result = jdbcTemplate.query(sql, (rs, rowNum) ->
                    new ProductDTO(
                            rs.getString("product_id"),
                            rs.getString("product_name"),
                            rs.getString("model"),
                            rs.getBigDecimal("price")
                    ), productId);

            log.info("[Product-Repository] SQL 执行成功，结果数量: {}",
                    result.size());

            return result.stream().findFirst();

        } catch (Exception e) {
            log.error("[Product-Repository] SQL 执行失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("[Product-Repository] SQL 执行耗时: {} ms", cost);
        }
    }
}