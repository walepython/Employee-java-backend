package com.pythonboy.EmployeeApi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "The walepython EMS App",
				description = "Backend Rest Api for Employee Management System",
				version ="v1.0",
				contact = @Contact(
						name = "Adewale oluwafemi",
						email = "walepython@gmail.com"
				)
		)
)
public class EmployeeApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApiApplication.class, args);


		// URL to access the swagger UI
		//http://localhost:8081/swagger-ui/index.html
	}

}
