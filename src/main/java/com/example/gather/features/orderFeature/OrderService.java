package com.example.gather.features.orderFeature;

import com.example.gather.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {

    Page<OrderDto> findAllOrderDetails(Pageable pageable);
    Page<Order> findByCustomerName(String customerName, Pageable pageable);
    Page<Order> findByCustomerEmail(String customerEmail, Pageable pageable);
    void createOrder(OrderDto orderDto);
    void updateOrder(OrderDto orderDto);
    void deleteOrder(int orderId);
}
