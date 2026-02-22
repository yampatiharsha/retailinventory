package com.inventory.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.inventory.app.entity.Product;
import com.inventory.app.repository.ProductRepository;

@SpringBootApplication
public class RetailinventoryApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(RetailinventoryApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 800, 50);

        repo.save(p1);
        repo.save(p2);

        Product product = repo.findById(1L).orElse(null);
        System.out.println(product.getName());

        product.setPrice(70000);
        repo.save(product);

        repo.deleteById(2L);
    }
}