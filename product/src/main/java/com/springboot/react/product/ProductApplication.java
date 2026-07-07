package com.springboot.react.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class ProductApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(ProductApplication.class, args);
//	}
//
//}


@SpringBootApplication
public class ProductApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(ProductApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(ProductApplication.class, args);
    }
}
