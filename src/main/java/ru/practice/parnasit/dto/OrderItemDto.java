package ru.practice.parnasit.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItemDto {
    private String productName;
    private Integer quantity;
    private BigDecimal price;
}