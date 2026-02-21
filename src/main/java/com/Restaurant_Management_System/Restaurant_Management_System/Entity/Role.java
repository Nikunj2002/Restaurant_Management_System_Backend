package com.Restaurant_Management_System.Restaurant_Management_System.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Role extends BaseEntity {

    @Column(unique = true)
    private String name; // ADMIN, WAITER, CUSTOMER, MANAGER
}