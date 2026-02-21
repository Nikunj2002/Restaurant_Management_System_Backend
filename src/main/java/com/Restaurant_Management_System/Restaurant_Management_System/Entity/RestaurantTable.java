package com.Restaurant_Management_System.Restaurant_Management_System.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class RestaurantTable extends BaseEntity {

    @Column(unique = true)
    private String tableNumber;

    private int capacity;

    private boolean occupied;
}
