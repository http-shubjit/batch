package com.example.batch;


import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class BatchApplication {
	
	@Autowired
	private static JobLauncher jobLauncher;
	
	public static void main(String[] args) {
		SpringApplication.run(BatchApplication.class, args);
		System.out.print("Hello World!" + args.toString());
		
	}


	

}
