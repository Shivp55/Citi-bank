package com.citibank.model;

import java.math.BigDecimal;
import java.time.Instant;

public class Transaction {
    private int id;
    private int pid;
    private BigDecimal amount;
    private String message;
    private Instant createdAt;

    public Transaction() {}

    public Transaction(int id, int pid, BigDecimal amount, String message, Instant createdAt) {
        this.id = id;
        this.pid = pid;
        this.amount = amount;
        this.message = message;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public int getPid() { return pid; }
    public BigDecimal getAmount() { return amount; }
    public String getMessage() { return message; }
    public Instant getCreatedAt() { return createdAt; }

    public void setId(int id) { this.id = id; }
    public void setPid(int pid) { this.pid = pid; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setMessage(String message) { this.message = message; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
