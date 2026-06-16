package ru.practice.parnasit.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateOrderRequest {
    private String customerName;
    private List<OrderItemDto> items;
}