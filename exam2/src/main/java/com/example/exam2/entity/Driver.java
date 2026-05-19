package com.example.exam2.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Driver {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String vehicleNumber;
    private String city;
    private String availabilityStatus;
} 
