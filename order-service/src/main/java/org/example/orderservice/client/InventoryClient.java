package org.example.orderservice.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class InventoryClient {

    private final RestTemplate restTemplate;

    public InventoryClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Call inventory-service to get stock information for a product.
     *
     * @param productId product ID
     * @return stock description
     */
    public String getStock(String productId) {
        // "inventory-service" is the Eureka service name
        String url = "http://inventory-service/inventory/stock/" + productId;
        return restTemplate.getForObject(url, String.class);
    }
}
