package ru.practice.parnasit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.practice.parnasit.dto.CreateOrderRequest;
import ru.practice.parnasit.entity.Order;
import ru.practice.parnasit.enums.Status;
import ru.practice.parnasit.service.OrderService;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(summary = "Create order")
    public ResponseEntity<Order> createOrder(@RequestBody CreateOrderRequest request) {
        return new ResponseEntity<>(orderService.createOrder(request), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get orders with filter and pagination")
    public ResponseEntity<Page<Order>> getOrders(
            @RequestParam(required = false) Status status,
            Pageable pageable) {
        return ResponseEntity.ok(orderService.getOrders(status, pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<Order> getOrderById(@PathVariable UUID id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update order status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable UUID id,
            @RequestParam Status status) {
        return ResponseEntity.ok(orderService.updateStatus(id, status));
    }

    @GetMapping("/total-amount")
    @Operation(summary = "Get total amount by customer name")
    public ResponseEntity<BigDecimal> getTotalAmountByCustomer(@RequestParam String customerName) {
        return ResponseEntity.ok(orderService.getTotalAmountByCustomer(customerName));
    }
}