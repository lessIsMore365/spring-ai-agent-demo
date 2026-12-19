package org.example.springaiagentdemo.repository;

import org.example.springaiagentdemo.dto.OrderDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {

    private static final Logger log =
            LoggerFactory.getLogger(OrderRepository.class);

    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<OrderDTO> findByOrderId(String orderId) {

        long start = System.nanoTime();

        log.info("[Order-Repository] 开始执行订单查询 SQL，orderId={}",
                orderId);

        String sql = """
                SELECT o.order_id, o.product_id,
                       p.product_name, o.quantity,
                       o.amount, o.status, o.purchase_time
                FROM biz_order o
                JOIN biz_product p
                  ON o.product_id = p.product_id
                WHERE o.order_id = ?
                """;

        try {
            List<OrderDTO> result = jdbcTemplate.query(sql, (rs, rowNum) ->
                    new OrderDTO(
                            rs.getString("order_id"),
                            rs.getString("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("quantity"),
                            rs.getBigDecimal("amount"),
                            rs.getString("status"),
                            rs.getTimestamp("purchase_time")
                                    .toLocalDateTime()
                    ), orderId);

            log.info("[Order-Repository] SQL 执行成功，结果数量: {}",
                    result.size());

            return result.stream().findFirst();

        } catch (Exception e) {
            log.error("[Order-Repository] SQL 执行失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("[Order-Repository] SQL 执行耗时: {} ms", cost);
        }
    }

    public List<OrderDTO> findByUserId(String userId) {

        long start = System.nanoTime();

        log.info("[Order-Repository] 开始查询用户订单，userId={}",
                userId);

        String sql = """
                SELECT o.order_id, o.product_id,
                       p.product_name, o.quantity,
                       o.amount, o.status, o.purchase_time
                FROM biz_order o
                JOIN biz_product p
                  ON o.product_id = p.product_id
                WHERE o.user_id = ?
                ORDER BY o.purchase_time DESC
                """;

        try {
            List<OrderDTO> result = jdbcTemplate.query(sql, (rs, rowNum) ->
                    new OrderDTO(
                            rs.getString("order_id"),
                            rs.getString("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("quantity"),
                            rs.getBigDecimal("amount"),
                            rs.getString("status"),
                            rs.getTimestamp("purchase_time")
                                    .toLocalDateTime()
                    ), userId);

            log.info("[Order-Repository] 用户订单查询成功，数量: {}",
                    result.size());

            return result;

        } catch (Exception e) {
            log.error("[Order-Repository] 用户订单查询失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("[Order-Repository] SQL 执行耗时: {} ms", cost);
        }
    }
}