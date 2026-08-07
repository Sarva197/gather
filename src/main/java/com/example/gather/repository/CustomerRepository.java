package com.example.gather.repository;

import com.example.gather.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
    List<Customer> findByUsername(String username);

    @Override
    Page<Customer> findAll(Pageable pageable);
}
