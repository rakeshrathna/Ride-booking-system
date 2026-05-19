package com.example.exam2.entity;

public class DriverEarnings {
    private Long id;
    private String name;
    private Double totalEarnings;

    public DriverEarnings(Long id, String name, Double totalEarnings) {
        this.id = id;
        this.name = name;
        this.totalEarnings = totalEarnings;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalEarnings(Double totalEarnings) {
        this.totalEarnings = totalEarnings;
    }
}