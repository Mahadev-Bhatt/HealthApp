package com.vilt.brahmaputra.diet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;



@SpringBootApplication
@EnableDiscoveryClient 
@EnableFeignClients
public class DietApplication {
    public static void main(String[] args) {
        SpringApplication.run(DietApplication.class, args);
    }
}
