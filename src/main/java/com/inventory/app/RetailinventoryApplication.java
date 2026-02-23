package com.inventory.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
        repo.save(new Product("Keyboard", "Electronics", 1500, 20));
        repo.save(new Product("Monitor", "Electronics", 12000, 5));
        repo.save(new Product("Chair", "Furniture", 5000, 15));
        repo.save(new Product("Desk", "Furniture", 8000, 7));
        repo.save(new Product("Notebook", "Stationery", 50, 200));
        repo.save(new Product("Pen", "Stationery", 10, 500));

        Product product = repo.findById(1L).orElse(null);
        System.out.println(product.getName());

        product.setPrice(70000);
        repo.save(product);

        repo.deleteById(2L);
     // Sorting
        repo.findAllByPriceAsc().forEach(p -> System.out.println(p.getName()));
        repo.findAllByPriceDesc().forEach(p -> System.out.println(p.getName()));
        repo.sortByQuantityDesc().forEach(p -> System.out.println(p.getName()));

        // Pagination
        Pageable firstPage = PageRequest.of(0, 3);
        repo.findAllWithPagination(firstPage).forEach(p -> System.out.println(p.getName()));

        Pageable secondPage = PageRequest.of(1, 3);
        repo.findAllWithPagination(secondPage).forEach(p -> System.out.println(p.getName()));

        // Aggregate
        System.out.println("Total Products: " + repo.countAllProducts());
        System.out.println("Available Products: " + repo.countAvailableProducts());

        repo.countGroupedByDescription()
            .forEach(obj -> System.out.println(obj[0] + " -> " + obj[1]));

        Object[] minMax = repo.findMinAndMaxPrice();
        System.out.println("Min Price: " + minMax[0]);
        System.out.println("Max Price: " + minMax[1]);

        // Price Range
        repo.findProductsInPriceRange(1000, 10000)
            .forEach(p -> System.out.println(p.getName()));

        // LIKE
        repo.findByNameStartingWith("P")
            .forEach(p -> System.out.println(p.getName()));

        repo.findByNameEndingWith("r")
            .forEach(p -> System.out.println(p.getName()));

        repo.findByNameContaining("oo")
            .forEach(p -> System.out.println(p.getName()));

        repo.findByNameLength(3)
            .forEach(p -> System.out.println(p.getName()));
    }
}