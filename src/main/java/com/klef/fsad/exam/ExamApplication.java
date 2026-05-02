package com.klef.fsad.exam;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ExamApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExamApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadData(ShipmentRepository repository) {
		return args -> {

			if (repository.count() == 0) {
				repository.save(new Shipment(1L, "Laptop Delivery", "2026-05-01", "Shipped"));
				repository.save(new Shipment(2L, "Mobile Phone", "2026-05-02", "Processing"));
				System.out.println("Initial data allocated in the database.");
			}
		};
	}

}
