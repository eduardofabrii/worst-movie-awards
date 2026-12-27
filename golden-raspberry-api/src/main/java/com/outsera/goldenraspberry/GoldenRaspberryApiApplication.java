package com.outsera.goldenraspberry;

import com.outsera.goldenraspberry.importer.CsvImporter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GoldenRaspberryApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GoldenRaspberryApiApplication.class, args);

		try {
			CsvImporter reader = new CsvImporter();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
