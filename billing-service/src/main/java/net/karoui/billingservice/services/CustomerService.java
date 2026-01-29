package net.karoui.billingservice.services;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import net.karoui.billingservice.feign.CustomerServiceRestClient;
import net.karoui.billingservice.model.Customer;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerServiceRestClient restClient;
    private final CacheManager cacheManager;

    public CustomerService(CustomerServiceRestClient restClient, CacheManager cacheManager) {
        this.restClient = restClient;
        this.cacheManager = cacheManager;
    }

    @CircuitBreaker(name = "customerService", fallbackMethod = "getCustomerFromCache")
    @CachePut(value = "customers", key = "#id") // Met à jour le cache à chaque succès
    public Customer getCustomer(Long id) {
        return restClient.findCustomerById(id);
    }

    // Méthode appelée si le service Customer est KO
    public Customer getCustomerFromCache(Long id, Throwable exception) {
        Cache cache = cacheManager.getCache("customers");
        if (cache != null && cache.get(id) != null) {
            return cache.get(id, Customer.class);
        }
        // Fallback ultime si même le cache est vide
        Customer customer = new Customer();
        customer.setId(id);
        customer.setName("Client non disponible (Cache vide)");
        return customer;
    }
}
