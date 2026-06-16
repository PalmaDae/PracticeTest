package ru.practice.parnasit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreatedMessage {
    private UUID orderId;
    private String customerName;
    private BigDecimal totalAmount;
}