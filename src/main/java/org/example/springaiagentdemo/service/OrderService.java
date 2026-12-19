package org.example.springaiagentdemo.service;

import org.example.springaiagentdemo.dto.OrderDTO;
import org.example.springaiagentdemo.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private static final Logger log =
            LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderDTO getOrder(String orderId) {

        log.info("[Order-Service] 开始查询订单: {}", orderId);

        OrderDTO result = orderRepository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new IllegalArgumentException("订单不存在: " + orderId));

        log.info("[Order-Service] 订单查询成功: {}", orderId);

        return result;
    }

    public List<OrderDTO> getUserOrders(String userId) {

        log.info("[Order-Service] 查询用户订单: {}", userId);

        List<OrderDTO> result =
                orderRepository.findByUserId(userId);

        log.info("[Order-Service] 用户订单查询完成，数量: {}",
                result.size());

        return result;
    }
}