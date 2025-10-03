package com.codingshuttle.ecommerce.order_service.repositories;

import com.codingshuttle.ecommerce.order_service.entities.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Orders,Long> {
}
