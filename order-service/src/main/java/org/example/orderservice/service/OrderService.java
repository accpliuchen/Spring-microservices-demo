package org.example.orderservice.service;

import org.example.orderservice.client.InventoryClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final InventoryClient inventoryClient;
    private final StringRedisTemplate redisTemplate;

    public OrderService(InventoryClient inventoryClient,
                        StringRedisTemplate redisTemplate) {
        this.inventoryClient = inventoryClient;
        this.redisTemplate = redisTemplate;
    }

    /**
     * Get stock for a product via inventory-service, with Redis caching.
     *
     * @param productId product ID
     * @return stock description (cached if available)
     */
    public String getStockWithCache(String productId) {
        String key = "stock:" + productId;
        String stock;

        // ① 先尝试从 Redis 读缓存，连不上就忽略
        try {
            String cached = redisTemplate.opsForValue().get(key);

            if (cached != null) {
                return "[from redis] " + cached;
            }
        } catch (RedisConnectionFailureException e) {
            log.warn("Redis not available when reading cache, fallback to direct call", e);
        }

        // ② 调用 inventory-service（这是核心业务，必须成功）
        stock = inventoryClient.getStock(productId);
        log.info("Get stock from cache for {}", productId);
        // ③ 再尝试写回 Redis，连不上就算了，不影响接口返回
        try {
            redisTemplate.opsForValue().set(key, stock, Duration.ofMinutes(1));
        } catch (RedisConnectionFailureException e) {
            log.warn("Redis not available when writing cache, ignore and continue", e);
        }

        return "[from inventory-service] " + stock;
    }
}
