package com.inventory.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory.app.entity.Product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
	@Query("FROM Product p ORDER BY p.price ASC")
	List<Product> findAllByPriceAsc();

	@Query("FROM Product p ORDER BY p.price DESC")
	List<Product> findAllByPriceDesc();
	@Query("FROM Product p ORDER BY p.quantity DESC")
	List<Product> sortByQuantityDesc();
	@Query("FROM Product p")
	Page<Product> findAllWithPagination(Pageable pageable);
	// a. Count total products
	@Query("SELECT COUNT(p) FROM Product p")
	Long countAllProducts();

	// b. Count products where quantity > 0
	@Query("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0")
	Long countAvailableProducts();

	// c. Count grouped by description
	@Query("SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description")
	List<Object[]> countGroupedByDescription();

	// d. Min & Max price
	@Query("SELECT MIN(p.price), MAX(p.price) FROM Product p")
	Object[] findMinAndMaxPrice();
	@Query("SELECT p.description, SUM(p.quantity) FROM Product p GROUP BY p.description")
	List<Object[]> groupByDescription();
	@Query("FROM Product p WHERE p.price BETWEEN :min AND :max")
	List<Product> findProductsInPriceRange(double min, double max);
	// a. Starts with
	@Query("FROM Product p WHERE p.name LIKE ?1%")
	List<Product> findByNameStartingWith(String prefix);

	// b. Ends with
	@Query("FROM Product p WHERE p.name LIKE %?1")
	List<Product> findByNameEndingWith(String suffix);

	// c. Contains
	@Query("FROM Product p WHERE p.name LIKE %?1%")
	List<Product> findByNameContaining(String pattern);

	// d. Exact length
	@Query("FROM Product p WHERE LENGTH(p.name) = ?1")
	List<Product> findByNameLength(int length);
}