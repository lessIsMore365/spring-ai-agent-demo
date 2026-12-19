package org.example.springaiagentdemo.tools;

import org.example.springaiagentdemo.dto.OrderDTO;
import org.example.springaiagentdemo.dto.ProductDTO;
import org.example.springaiagentdemo.security.CurrentUserProvider;
import org.example.springaiagentdemo.service.OrderService;
import org.example.springaiagentdemo.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerServiceTools {

    private static final Logger log =
            LoggerFactory.getLogger(CustomerServiceTools.class);

    private final OrderService orderService;
    private final ProductService productService;
    private final CurrentUserProvider currentUserProvider;

    public CustomerServiceTools(
            OrderService orderService,
            ProductService productService,
            CurrentUserProvider currentUserProvider) {

        this.orderService = orderService;
        this.productService = productService;
        this.currentUserProvider = currentUserProvider;
    }

    @Tool(description = "根据订单编号查询订单详情，包括商品名称、购买时间、订单金额和订单状态")
    public OrderDTO getOrder(
            @ToolParam(description = "订单编号") String orderId) {

        long start = System.nanoTime();

        log.info("[Tool] 模型请求调用工具: getOrder");
        log.info("[Tool] 参数 orderId: {}", orderId);

        try {
            OrderDTO result = orderService.getOrder(orderId);

            log.info("[Tool] getOrder 执行成功");
            log.debug("[Tool] 查询结果: {}", result);

            return result;

        } catch (Exception e) {
            log.error("[Tool] getOrder 执行失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("[Tool] getOrder 执行耗时: {} ms", cost);
        }
    }

    @Tool(description = "查询当前登录用户的所有订单，不能查询其他用户的订单")
    public List<OrderDTO> getUserOrders() {

        long start = System.nanoTime();

        log.info("[Tool] 模型请求调用工具: getUserOrders");

        try {
            String userId = currentUserProvider.getCurrentUserId();

            log.info("[Tool] 当前登录用户: {}", userId);

            List<OrderDTO> result =
                    orderService.getUserOrders(userId);

            log.info("[Tool] getUserOrders 查询到 {} 条订单", result.size());

            return result;

        } catch (Exception e) {
            log.error("[Tool] getUserOrders 执行失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("[Tool] getUserOrders 执行耗时: {} ms", cost);
        }
    }

    @Tool(description = "根据商品编号查询商品详情，包括商品名称、型号和价格")
    public ProductDTO getProduct(
            @ToolParam(description = "商品编号") String productId) {

        long start = System.nanoTime();

        log.info("[Tool] 模型请求调用工具: getProduct");
        log.info("[Tool] 参数 productId: {}", productId);

        try {
            ProductDTO result = productService.getProduct(productId);

            log.info("[Tool] getProduct 执行成功");
            log.debug("[Tool] 查询结果: {}", result);

            return result;

        } catch (Exception e) {
            log.error("[Tool] getProduct 执行失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("[Tool] getProduct 执行耗时: {} ms", cost);
        }
    }
}