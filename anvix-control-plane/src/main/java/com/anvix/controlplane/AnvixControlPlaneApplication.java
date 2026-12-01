package com.anvix.controlplane;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.anvix")
public class AnvixControlPlaneApplication {

    public static void main(String[] args) {
        SpringApplication.run(AnvixControlPlaneApplication.class, args);
    }
}
