package org.example.orderservice.controller;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import org.example.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public String getOrder(@PathVariable String id) {
        // For demo purpose, just return a simple string
        return "Order " + id + " loaded.";
    }

    /**
     * Call inventory-service and cache the stock result in Redis.
     */
    @GetMapping("/{id}/with-stock")
    public String getOrderWithStock(@PathVariable String id) {
        String stockInfo = orderService.getStockWithCache(id);
        return "Order " + id + " placed. " + stockInfo;
    }

    // DTO: 订单详情
    public static class OrderDetail {
        private String id;
        private BigDecimal amount;
        private String status;
        private Instant createdAt;
        private String fromService;

        public OrderDetail(String id, BigDecimal amount, String status,
                           Instant createdAt, String fromService) {
            this.id = id;
            this.amount = amount;
            this.status = status;
            this.createdAt = createdAt;
            this.fromService = fromService;
        }

        public String getId() {
            return id;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public String getStatus() {
            return status;
        }

        public Instant getCreatedAt() {
            return createdAt;
        }

        public String getFromService() {
            return fromService;
        }
    }

    // DTO: 创建订单请求
    public static class CreateOrderRequest {
        private BigDecimal amount;

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }
}
