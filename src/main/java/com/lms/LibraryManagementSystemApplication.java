package com.lms;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title =" Library Management System"																											
									,version ="1.0"
									,description ="This Application Contains REST-APIs relate to Library Management System ")
		,servers = {@Server(url ="http://localhost:8082",description = "local server")})
public class LibraryManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementSystemApplication.class, args);
	}
@Bean
ModelMapper getModelMapper()
{
	return new ModelMapper();
}
}

//swagger documentation:
//tester
//frontend developer
