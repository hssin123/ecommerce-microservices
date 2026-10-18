package org.example.favorie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "org.example.favorie.clientfeign")

public class FavorieApplication {

	public static void main(String[] args) {
		SpringApplication.run(FavorieApplication.class, args);
	}

}
