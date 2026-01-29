package net.karoui.billingservice.web;

import net.karoui.billingservice.entities.Bill;
import net.karoui.billingservice.entities.ProductItem;
import net.karoui.billingservice.feign.CustomerServiceRestClient;
import net.karoui.billingservice.feign.InventoryServiceRestClient;
import net.karoui.billingservice.model.Customer;
import net.karoui.billingservice.model.Product;
import net.karoui.billingservice.repository.BillRepository;
import net.karoui.billingservice.repository.ProductItemRepository;
import net.karoui.billingservice.services.CustomerService;
import net.karoui.billingservice.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BillRestController {
    @Autowired
    private BillRepository billRepository;
    @Autowired
    private ProductItemRepository productItemRepository;
    @Autowired
    private CustomerServiceRestClient customerServiceRestClient;
    @Autowired
    private InventoryServiceRestClient inventoryServiceRestClient;
    @Autowired
    CustomerService customerService;
    @Autowired
    private ProductService productService; // Nouveau service injecté

   /* @GetMapping("/bills/{id}")
    public Bill getBillById (@PathVariable Long id){
    Bill bill =  billRepository.findById(id).get();
    Customer customer= customerServiceRestClient.findCustomerById(bill.getCustomerId());
    bill.setCustomer(customer);

        bill.getProductItems().forEach(pi ->{
            pi.setProduct(
                    inventoryServiceRestClient.getProduct(pi.getProductId()));
                }
                );

    return bill;*/
   @GetMapping("/bills/{id}")
   public Bill getBillById (@PathVariable Long id){
       Bill bill = billRepository.findById(id).orElseThrow();

       // Client via Circuit Breaker + Cache
       bill.setCustomer(customerService.getCustomer(bill.getCustomerId()));

       // Produits via Circuit Breaker + Cache
       bill.getProductItems().forEach(pi -> {
           pi.setProduct(productService.getProduct(pi.getProductId()));
       });

       return bill;
   }
        }


