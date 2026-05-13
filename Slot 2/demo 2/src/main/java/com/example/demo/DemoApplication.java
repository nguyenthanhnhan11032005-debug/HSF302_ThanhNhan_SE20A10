package com.example.demo;

import com.example.demo.service.StudentService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	@Bean
	public CommandLineRunner demo(StudentService service) {
		return args -> {
			service.createStudent("Nguyen Thanh Nhan", "nguyenthanhnhan11032005@gmail.com", 21);
			service.createStudent("Tran thi B", "b@fpt.edu.vn", 20);
			service.printAll();
		};
	}
}
