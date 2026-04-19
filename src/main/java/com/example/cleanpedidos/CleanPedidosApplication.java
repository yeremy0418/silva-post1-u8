package com.example.cleanpedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example")
public class CleanPedidosApplication {

	public static void main(String[] args) {
		SpringApplication.run(CleanPedidosApplication.class, args);
	}

}
