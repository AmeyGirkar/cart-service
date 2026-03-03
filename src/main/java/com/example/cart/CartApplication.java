package com.example.cart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class CartApplication {

    public static void main(String[] args) {
        SpringApplication.run(CartApplication.class, args);
    }

    @GetMapping("/")
    public Map<String, String> status() {
        Map<String, String> status = new HashMap<>();
        status.put("service", "Cart Service");
        status.put("status", "running");
        return status;
    }

    @GetMapping("/cart")
    public Map<String, Object> getCart() {
        Map<String, Object> cart = new HashMap<>();
        cart.put("items", new String[]{"Laptop"});
        cart.put("total", 1200);
        return cart;
    }
}
