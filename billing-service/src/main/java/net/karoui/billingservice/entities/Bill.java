package net.karoui.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.karoui.billingservice.model.Customer;
import net.karoui.billingservice.model.Product;

import java.util.Date;
import java.util.List;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Bill {
    @Id @GeneratedValue
    private Long id;
    private Date billingDate;
    private long customerId;
    @OneToMany (mappedBy = "bill")
    private List<ProductItem> productItems;
    @Transient
    private Customer customer;


}
