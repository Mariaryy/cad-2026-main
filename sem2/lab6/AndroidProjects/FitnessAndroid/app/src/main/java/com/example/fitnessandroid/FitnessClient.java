package com.example.fitnessandroid;

public class FitnessClient {

    private Long id;
    private String name;
    private String phone;
    private String membership;
    private boolean paid;
    private String createdAt;
    private String priority;

    public FitnessClient() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getMembership() { return membership; }
    public boolean isPaid() { return paid; }
    public String getCreatedAt() { return createdAt; }
    public String getPriority() { return priority; }
}