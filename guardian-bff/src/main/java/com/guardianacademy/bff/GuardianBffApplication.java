package com.guardianacademy.bff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients // Habilita el patrón Factory para nuestros clientes HTTP
public class GuardianBffApplication {
    public static void main(String[] args) {
        SpringApplication.run(GuardianBffApplication.class, args);
    }
}