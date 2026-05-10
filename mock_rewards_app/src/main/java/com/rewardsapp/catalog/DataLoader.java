package com.rewardsapp.catalog;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final CatalogRepository repo;

    public DataLoader(CatalogRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        repo.saveAll(List.of(
                new Catalog("iPad", 499.99f),
                new Catalog("AirPods Pro", 249.99f),
                new Catalog("MacBook Air", 1099.99f),
                new Catalog("Apple Watch", 399.99f),
                new Catalog("iPhone 15", 799.99f),
                new Catalog("Samsung Galaxy S24", 749.99f),
                new Catalog("Sony WH-1000XM5 Headphones", 279.99f),
                new Catalog("Nintendo Switch", 299.99f),
                new Catalog("PlayStation 5 Controller", 69.99f),
                new Catalog("Kindle Paperwhite", 139.99f),
                new Catalog("GoPro Hero 12", 349.99f),
                new Catalog("Fitbit Charge 6", 159.99f),
                new Catalog("Bose SoundLink Speaker", 129.99f),
                new Catalog("Logitech MX Master 3 Mouse", 99.99f),
                new Catalog("Mechanical Keyboard", 89.99f),
                new Catalog("USB-C Hub", 49.99f),
                new Catalog("27-inch Monitor", 329.99f),
                new Catalog("Webcam 4K", 119.99f),
                new Catalog("External SSD 1TB", 89.99f),
                new Catalog("Smart Home Hub", 59.99f)
        ));
    }
}

