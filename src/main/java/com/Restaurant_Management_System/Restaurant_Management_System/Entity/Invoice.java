package com.Restaurant_Management_System.Restaurant_Management_System.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Invoice extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "order_id", unique = true)
    private Order order;

    @Column(unique = true)
    private String invoiceNumber;

    private BigDecimal subTotal;

    private BigDecimal taxAmount;

    private BigDecimal discountAmount;

    private BigDecimal grandTotal;

    private String pdfPath; // stored file path or S3 URL

    private LocalDateTime generatedAt;
}