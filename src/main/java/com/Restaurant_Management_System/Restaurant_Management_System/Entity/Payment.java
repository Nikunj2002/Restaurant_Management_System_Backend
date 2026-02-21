package com.Restaurant_Management_System.Restaurant_Management_System.Entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Payment extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;
    // CASH, CARD, UPI

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;
    // PENDING, SUCCESS, FAILED

    private String transactionId;
}