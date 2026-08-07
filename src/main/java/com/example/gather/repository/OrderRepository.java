package com.example.gather.repository;

import com.example.gather.features.orderFeature.OrderDto;
import com.example.gather.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    Page<Order> findAll(Pageable pageable);
    @Query(
            value = "select new com.example.gather.features.orderFeature.OrderDto(" +
                    "cu.customerId, cu.username, cu.phone, cu.alternatePhone, cu.email, cu.address, cu.zipcode, " +
                    "o.orderId, oi.id, oi.quantity, oi.priceAtPurchase, " +
                    "p.productId, p.productName, p.displayName, p.unit, p.isAvailable) " +
                    "from Order o " +
                    "join o.orderItem oi " +
                    "join o.customer cu " +
                    "join oi.product p " +
                    "order by o.orderId desc",
            countQuery = "select count(oi) from Order o join o.orderItem oi"
    )
    Page<OrderDto> findAllOrderDetails(Pageable pageable);
    Page<Order> findByCustomerUsername(String customerName, Pageable pageable);
    Page<Order> findByCustomerEmail(String customerEmail, Pageable pageable);
}
