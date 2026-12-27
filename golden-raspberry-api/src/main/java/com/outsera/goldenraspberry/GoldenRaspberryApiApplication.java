package com.outsera.goldenraspberry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GoldenRaspberryApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GoldenRaspberryApiApplication.class, args);

		try {
			CSVReader reader = new CSVReader();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
