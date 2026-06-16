package ru.practice.parnasit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.practice.parnasit.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
