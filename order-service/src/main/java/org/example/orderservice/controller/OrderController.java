package org.example.orderservice.controller;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @GetMapping("/{id}")
    public OrderDetail getOrder(@PathVariable String id) {
        return new OrderDetail(
                id,
                new BigDecimal("12.34"),
                "CREATED",
                Instant.now(),
                "order-service"
        );
    }

    @PostMapping("/create")
    public OrderDetail createOrder(@RequestBody CreateOrderRequest req) {
        String id = UUID.randomUUID().toString();
        return new OrderDetail(
                id,
                req.getAmount(),
                "CREATED",
                Instant.now(),
                "order-service"
        );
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
