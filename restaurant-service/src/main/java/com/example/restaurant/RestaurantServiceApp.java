package com.example.restaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
public class RestaurantServiceApp {
    public static void main(String[] args) {
        SpringApplication.run(RestaurantServiceApp.class, args);
    }
}

@RestController
class MenuController {
    private final Map<String, Double> menuPrices =
            new HashMap<>(Map.of("pizza", 120.0, "burger", 90.0));

    @GetMapping("/menu/price")
    public Double price(@RequestParam String item) {
        return menuPrices.get(item);
    }
}
