package ru.practice.parnasit.util;

import org.springframework.stereotype.Component;
import ru.practice.parnasit.dto.CreateOrderRequest;
import ru.practice.parnasit.dto.OrderCreatedMessage;
import ru.practice.parnasit.entity.Order;
import ru.practice.parnasit.entity.OrderItem;
import ru.practice.parnasit.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

@Component
public class OrderMapper {

    public Order toEntity(CreateOrderRequest request) {
        Order order = new Order();
        order.setId(UUID.randomUUID());
        order.setCustomerName(request.getCustomerName());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(Status.PROCESSING);

        if (request.getItems() != null) {
            order.setOrderItems(new ArrayList<>());
            request.getItems().forEach(itemDto -> {
                OrderItem item = new OrderItem();
                item.setProductName(itemDto.getProductName());
                item.setQuantity(itemDto.getQuantity());
                item.setPrice(itemDto.getPrice());
                order.getOrderItems().add(item);
            });
        }
        return order;
    }

    public OrderCreatedMessage toMessage(Order order, BigDecimal totalAmount) {
        return new OrderCreatedMessage(
                order.getId(),
                order.getCustomerName(),
                totalAmount
        );
    }
}