package net.karoui.inventoryservice;

import net.karoui.inventoryservice.entities.Product;
import net.karoui.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}
@Bean
	CommandLineRunner  start (ProductRepository productRepository){
		return args -> {
			productRepository.save(Product.builder()
					.name("Computer")
					.price(2500)
					.quantity(25)
					.build());
			productRepository.save(Product.builder()
					.name("Printer")
					.price(250)
					.quantity(40)
					.build());
			productRepository.save(Product.builder()
					.name("SmartPhone")
					.price(1500)
					.quantity(35)
					.build());
			productRepository.save(Product.builder()
					.name("Tablet")
					.price(1850)
					.quantity(60)
					.build());
		};
}
}
