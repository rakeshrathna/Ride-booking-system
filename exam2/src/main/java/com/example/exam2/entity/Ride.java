package com.example.exam2.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ride {

    @Id
    @GeneratedValue
    private Long id;

    private Long riderId;
    private Long driverId;

    private Double distance;
    private Double fare;

    private String status;
}
