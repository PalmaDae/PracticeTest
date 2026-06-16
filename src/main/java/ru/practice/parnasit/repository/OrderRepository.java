package ru.practice.parnasit.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.practice.parnasit.entity.Order;
import ru.practice.parnasit.entity.OrderItem;
import ru.practice.parnasit.enums.Status;

import java.math.BigDecimal;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    Page<Order> findByStatus(Status status, Pageable pageable);

    @Query("SELECT COALESCE(SUM(i.price * i.quantity), 0) FROM Order o JOIN o.orderItems i WHERE o.customerName = :customerName")
    BigDecimal calculateTotalAmountByCustomerName(@Param("customerName") String customerName);
}
