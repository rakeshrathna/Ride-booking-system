package com.example.exam2.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rider {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String phone;
    private String city;
    private String location;
}
