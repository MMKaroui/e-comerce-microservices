package net.karoui.billingservice.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import net.karoui.billingservice.model.Product;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class ProductItem {
@Id  @GeneratedValue
    private Long id;
    private long productId;
    private int quantity;
    private double price;
     @ManyToOne
     @JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
    private Bill bill;
    @Transient
    private Product product;


}
