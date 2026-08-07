package com.example.gather.features.orderFeature;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDto {

    private int orderId;

    private String customerName;

    private String customerPhone;

    private String customerEmail;

    private String customerAddress;

    private String customerCity;

    private int customerId;

    private String alternatePhone;

    private int zipcode;

    private Long orderItemId;

    private int orderedQuantity;

    private double priceAtOrder;

    private int productId;

    private String productName;

    private String displayName;

    private String unit;

    private boolean isAvailable;

    public OrderDto(
            int customerId,
            String customerName,
            String customerPhone,
            String alternatePhone,
            String customerEmail,
            String customerAddress,
            int zipcode,
            int orderId,
            Long orderItemId,
            int orderedQuantity,
            double priceAtOrder,
            int productId,
            String productName,
            String displayName,
            String unit,
            boolean isAvailable
    ) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.alternatePhone = alternatePhone;
        this.customerEmail = customerEmail;
        this.customerAddress = customerAddress;
        this.zipcode = zipcode;
        this.orderId = orderId;
        this.orderItemId = orderItemId;
        this.orderedQuantity = orderedQuantity;
        this.priceAtOrder = priceAtOrder;
        this.productId = productId;
        this.productName = productName;
        this.displayName = displayName;
        this.unit = unit;
        this.isAvailable = isAvailable;
    }
}
