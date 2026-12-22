package com.example.demo.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "membership_plans")
public class MembershipPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "duration_days", nullable = false)
    private int durationDays;

    @Column(name = "visits_limit")
    private Integer visitsLimit;

    public MembershipPlan() {}

    public MembershipPlan(String name, BigDecimal price, int durationDays, Integer visitsLimit) {
        this.name = name;
        this.price = price;
        this.durationDays = durationDays;
        this.visitsLimit = visitsLimit;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }

    public Integer getVisitsLimit() { return visitsLimit; }
    public void setVisitsLimit(Integer visitsLimit) { this.visitsLimit = visitsLimit; }
}