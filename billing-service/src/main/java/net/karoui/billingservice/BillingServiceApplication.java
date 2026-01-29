package net.karoui.billingservice;

import net.karoui.billingservice.entities.Bill;
import net.karoui.billingservice.entities.ProductItem;
import net.karoui.billingservice.repository.BillRepository;
import net.karoui.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
@EnableCaching
public class BillingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(BillRepository billRepository, ProductItemRepository productItemRepository) {
		return args -> {
			List<Long> customerIds = List.of(1L, 2L, 3L,4L,5L);
			List<Long> productIds = List.of(1L, 2L, 3L,4L);
			Random random = new Random();

			customerIds.forEach(clientId -> {
				// Using Builder for Bill
				Bill bill = billRepository.save(Bill.builder()
						.billingDate(new Date())
						.customerId(clientId)
						.build());

				productIds.forEach(productId -> {
					// Using Builder for ProductItem
					ProductItem productItem = ProductItem.builder()
							.price(1000 * Math.random() * 600)
							.quantity(random.nextInt(20))
							.productId(productId)
							.bill(bill)
							.build();

					productItemRepository.save(productItem);
				});
			});
		};
	}


}
