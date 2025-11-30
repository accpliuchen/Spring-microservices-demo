package org.example.inventoryservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @GetMapping("/stock/{productId}")
    public StockInfo getStock(@PathVariable String productId) {
        // 简单计算一个伪随机库存
        int stock = Math.abs(productId.hashCode()) % 100;
        return new StockInfo(productId, stock, "inventory-service");
    }

    // DTO: 库存信息
    public static class StockInfo {
        private String productId;
        private int stock;
        private String fromService;

        public StockInfo(String productId, int stock, String fromService) {
            this.productId = productId;
            this.stock = stock;
            this.fromService = fromService;
        }

        public String getProductId() {
            return productId;
        }

        public int getStock() {
            return stock;
        }

        public String getFromService() {
            return fromService;
        }
    }
}