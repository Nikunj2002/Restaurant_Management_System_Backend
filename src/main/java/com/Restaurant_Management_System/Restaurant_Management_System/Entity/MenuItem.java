package com.Restaurant_Management_System.Restaurant_Management_System.Entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter

public class MenuItem extends BaseEntity {

    private String name;

    private String description;

    private BigDecimal price;

    private boolean available;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}