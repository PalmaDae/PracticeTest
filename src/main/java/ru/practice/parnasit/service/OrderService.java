package ru.practice.parnasit.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.practice.parnasit.config.RabbitConfig;
import ru.practice.parnasit.dto.CreateOrderRequest;
import ru.practice.parnasit.dto.OrderCreatedMessage;
import ru.practice.parnasit.entity.Order;
import ru.practice.parnasit.entity.OrderItem;
import ru.practice.parnasit.enums.Status;
import ru.practice.parnasit.repository.OrderRepository;
import ru.practice.parnasit.util.OrderMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private OrderMapper orderMapper;

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        Order order = orderMapper.toEntity(request);

        BigDecimal totalAmount = order.getOrderItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order savedOrder = orderRepository.save(order);

        OrderCreatedMessage message = orderMapper.toMessage(savedOrder, totalAmount);

        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE_NAME,
                RabbitConfig.ROUTING_KEY,
                message
        );

        return savedOrder;
    }

    @Transactional(readOnly = true)
    public Page<Order> getOrders(Status status, Pageable pageable) {
        if (status != null) {
            return orderRepository.findByStatus(status, pageable);
        }
        return orderRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Order getOrderById(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found with id: " + id));
    }

    @Transactional
    public Order updateStatus(UUID id, Status status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Transactional(readOnly = true)
    public BigDecimal getTotalAmountByCustomer(String customerName) {
        return orderRepository.calculateTotalAmountByCustomerName(customerName);
    }
}