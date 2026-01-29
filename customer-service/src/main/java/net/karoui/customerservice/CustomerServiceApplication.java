package net.karoui.customerservice;

import net.karoui.customerservice.entities.Customer;
import net.karoui.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

@Bean
	CommandLineRunner start(CustomerRepository customerRepository){
		return args -> {
             customerRepository.save(Customer.builder().name("mohamed").email("med@gmail.com").build());
			customerRepository.save(Customer.builder().name("Imen").email("imen@gmail.com").build());
			customerRepository.save(Customer.builder().name("Yassine").email("yassine@mail.com").build());
			customerRepository.save(Customer.builder().name("riadh").email("riadh@mail.com").build());
			customerRepository.save(Customer.builder().name("Ali").email("ali@mail.com").build());
		};
}

}
