package com.example.demo;

public class FitnessClient {
    private static Long nextId = 1L;
    private Long id;
    private String name;
    private String membership;
    private boolean paid;

    public FitnessClient() {
        this.id = generateId();
    }

    public FitnessClient(String name, String membership) {
        this.id = generateId();
        this.name = name;
        this.membership = membership;
        this.paid = false;
    }

    private synchronized Long generateId() {
        return nextId++;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMembership() {
        return membership;
    }

    public void setMembership(String membership) {
        this.membership = membership;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}
