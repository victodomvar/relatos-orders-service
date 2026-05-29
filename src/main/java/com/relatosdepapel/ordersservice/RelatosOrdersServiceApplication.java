package com.relatosdepapel.ordersservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class RelatosOrdersServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RelatosOrdersServiceApplication.class, args);
    }
}
