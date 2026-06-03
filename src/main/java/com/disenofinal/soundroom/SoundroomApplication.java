package com.disenofinal.soundroom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoundroomApplication {

	public static void main(String[] args) {
		SpringApplication.run(SoundroomApplication.class, args);
		System.out.println("===================================================");
		System.out.println("Server esta encendido en el puerto:8080");
		System.out.println("===================================================");
	}

}
