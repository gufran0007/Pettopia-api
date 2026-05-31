package pettopia.api.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pettopia.api.com.entities.Product;

import java.time.LocalDate;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p FROM Product p
        WHERE p.isActive = true
        AND p.discontinued = false
        """)
    List<Product> findActiveProducts();
}
