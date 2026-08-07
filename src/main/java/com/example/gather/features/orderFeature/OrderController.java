package com.example.gather.features.orderFeature;

import com.example.gather.exception.ActionFailureException;
import com.example.gather.error.ErrorConstants;
import com.example.gather.util.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    };

    @GetMapping
    public ApiResponse getOrders(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "0") int size) {

        Page<OrderDto> orders;
        Pageable pageable = PageRequest.of(page, size);
        orders = orderService.findAllOrderDetails(pageable);
        if(null  == orders) {
            throw new ActionFailureException(ErrorConstants.ORDER_NOT_FOUND.getMessage(), ErrorConstants.ORDER_NOT_FOUND.getStatusCode());
        }
        return ApiResponse.builder()
                .statusCode(HttpStatus.OK.value())
                .message("Orders found successfully")
                .data(orders.getContent())
                .index(orders.getNumber())
                .totalPages(orders.getTotalPages())
                .error(null)
                .build();
    }
}
