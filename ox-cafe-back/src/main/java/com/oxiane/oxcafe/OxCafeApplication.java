package com.oxiane.oxcafe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.oxiane.oxcafe")
public class OxCafeApplication {
    public static void main(String[] args) {
        SpringApplication.run(OxCafeApplication.class, args);
    }
}
