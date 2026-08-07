package com.example.gather.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private int customerId;

    private String username;

    private String address;

    private String email;

    private String phone;

    private int zipcode;

    private String alternatePhone;

}
