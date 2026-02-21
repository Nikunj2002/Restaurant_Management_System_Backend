package com.Restaurant_Management_System.Restaurant_Management_System.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "orders")
public class Order extends BaseEntity{
	@ManyToOne
    private User customer;

    @ManyToOne
    private RestaurantTable table;

    @Enumerated(EnumType.STRING)
    private OrderStatus status; 
 // OPEN, PREPARING, COMPLETED...

    private BigDecimal totalAmount;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;
    


    @Enumerated(EnumType.STRING)
    private OrderSource source;   // WAITER, SELF_SERVICE

    private boolean checkoutDone = false;

    private LocalDateTime closedAt;

    private String customerNote; // special request
}
