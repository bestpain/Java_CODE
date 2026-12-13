package com.example.expensetracker.dto;

import java.math.BigDecimal;

public class UserResponse {
    private String id;
    private String name;
    private String email;
    private BigDecimal incomeLimit;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public BigDecimal getIncomeLimit() { return incomeLimit; }
    public void setIncomeLimit(BigDecimal incomeLimit) { this.incomeLimit = incomeLimit; }
}
