
package com.example.ecommerce_system.repository;

import com.example.ecommerce_system.model.Customer;
import com.example.ecommerce_system.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(Customer customer);
}