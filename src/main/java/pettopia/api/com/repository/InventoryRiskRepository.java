package pettopia.api.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pettopia.api.com.entities.Product;
import java.time.LocalDateTime;
import java.util.List;

public interface InventoryRiskRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p, COALESCE(SUM(oi.quantity), 0)
        FROM Product p
        LEFT JOIN p.orderItems oi
            ON oi.order.orderDate >= :since
            AND oi.order.orderStatus.status IN ('Shipped', 'Delivered')
        WHERE p.isActive = true AND p.discontinued = false
        GROUP BY p
    """)
    List<Object[]> findActiveProductsWithRecentSales(@Param("since") LocalDateTime since);
}