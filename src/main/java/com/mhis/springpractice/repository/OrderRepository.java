package com.mhis.springpractice.repository;

import com.mhis.springpractice.dto.OrderReportProjection;
import com.mhis.springpractice.entities.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Orders, Integer> {
    @Query(value = """
            SELECT
                p.product_id as productId,
                p.product_name as productName,
                o.customer_name as customerName,
                o.customer_email as customerEmail,
                oi.order_quantity as orderQuantity,
                p.product_price as productPrice,
                SUM(p.product_price * oi.order_quantity) as totalPrice
            FROM products p
            INNER JOIN order_items oi ON p.product_id = oi.product_id
            INNER JOIN orders o ON o.order_id = oi.order_id GROUP BY p.product_id, o.order_id, oi.order_items_id
            """, nativeQuery = true)
    List<OrderReportProjection> getOrderReport();
}
