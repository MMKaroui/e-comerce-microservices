package net.karoui.billingservice.services;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import net.karoui.billingservice.feign.InventoryServiceRestClient;
import net.karoui.billingservice.model.Product;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final InventoryServiceRestClient inventoryRestClient;
    private final CacheManager cacheManager;

    public ProductService(InventoryServiceRestClient inventoryRestClient, CacheManager cacheManager) {
        this.inventoryRestClient = inventoryRestClient;
        this.cacheManager = cacheManager;
    }

    @CircuitBreaker(name = "inventoryService", fallbackMethod = "getProductFromCache")
    @CachePut(value = "products", key = "#id")
    public Product getProduct(Long id) {
        return inventoryRestClient.getProduct(id);
    }

    // Fallback : Cherche dans le cache "products"
    public Product getProductFromCache(Long id, Throwable exception) {
        Cache cache = cacheManager.getCache("products");
        if (cache != null && cache.get(id) != null) {
            return cache.get(id, Product.class);
        }
        // Fallback ultime
        Product product = new Product();
        product.setId(id);
        product.setName("Produit non disponible (Hors ligne)");
        product.setPrice(0.0);
        return product;
    }
}
