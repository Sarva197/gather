package com.example.gather.features.orderFeature;

import com.example.gather.model.Order;
import com.example.gather.model.OrderItem;
import com.example.gather.repository.CustomerRepository;
import com.example.gather.repository.OrderRepository;
import com.example.gather.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    public final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(
            OrderRepository orderRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository
    ){
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public OrderDto mapToOrderDto(OrderDto dto) {
        return OrderDto.builder()
                .orderId(dto.getOrderId())
                .customerName(dto.getCustomerName())
                .customerPhone(dto.getCustomerPhone())
                .customerEmail(dto.getCustomerEmail())
                .customerAddress(dto.getCustomerAddress())
                .zipcode(dto.getZipcode())
                .alternatePhone(dto.getAlternatePhone())
                .build();
    }

    @Override
    public Page<Order> findByCustomerName(String customerName, Pageable pageable) {
        return orderRepository.findByCustomerUsername(customerName, pageable);
    }

    @Override
    public Page<Order> findByCustomerEmail(String customerEmail, Pageable pageable) {
        return orderRepository.findByCustomerEmail(customerEmail, pageable);
    }

    @Override
    public Page<OrderDto> findAllOrderDetails(Pageable pageable) {
        return orderRepository.findAllOrderDetails(pageable);
    }

    @Override
    public void createOrder(OrderDto orderDto) {
        Order order = new Order();
        order.setCustomer(customerRepository.findById(orderDto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + orderDto.getCustomerId())));

        OrderItem orderItem = buildOrderItem(orderDto, order);
        order.setOrderItem(List.of(orderItem));

        orderRepository.save(order);
    }

    @Override
    public void updateOrder(OrderDto orderDto) {
        Order order = orderRepository.findById(orderDto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderDto.getOrderId()));

        if (orderDto.getCustomerId() > 0) {
            order.setCustomer(customerRepository.findById(orderDto.getCustomerId())
                    .orElseThrow(() -> new RuntimeException("Customer not found with id: " + orderDto.getCustomerId())));
        }

        List<OrderItem> orderItems = order.getOrderItem() == null
                ? new ArrayList<>()
                : new ArrayList<>(order.getOrderItem());

        OrderItem orderItem = findOrderItem(orderItems, orderDto.getOrderItemId());
        if (orderItem == null) {
            orderItem = new OrderItem();
            orderItems.add(orderItem);
        }

        applyOrderItemDetails(orderItem, orderDto, order);
        order.setOrderItem(orderItems);

        orderRepository.save(order);
    }

    @Override
    public void deleteOrder(int orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        orderRepository.delete(order);
    }

    private OrderItem buildOrderItem(OrderDto orderDto, Order order) {
        OrderItem orderItem = new OrderItem();
        applyOrderItemDetails(orderItem, orderDto, order);
        return orderItem;
    }

    private void applyOrderItemDetails(OrderItem orderItem, OrderDto orderDto, Order order) {
        orderItem.setOrder(order);
        orderItem.setProduct(productRepository.findById(orderDto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + orderDto.getProductId())));
        orderItem.setQuantity(orderDto.getOrderedQuantity());
        orderItem.setPriceAtPurchase(orderDto.getPriceAtOrder());
    }

    private OrderItem findOrderItem(List<OrderItem> orderItems, Long orderItemId) {
        if (orderItemId == null) {
            return orderItems.isEmpty() ? null : orderItems.get(0);
        }

        return orderItems.stream()
                .filter(orderItem -> orderItemId.equals(orderItem.getId()))
                .findFirst()
                .orElse(null);
    }
}
