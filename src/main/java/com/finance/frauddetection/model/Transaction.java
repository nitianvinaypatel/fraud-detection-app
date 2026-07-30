package com.finance.frauddetection.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    public int id;
    public BigDecimal amount;
    public String txnCountry;
    public LocalDateTime txnTimeStamp;
    public String status;
    public int customerId;

    public Transaction(int id, BigDecimal amount, String txnCountry, LocalDateTime txnTimeStamp, String status, int customerId) {
        this.id = id;
        this.amount = amount;
        this.txnCountry = txnCountry;
        this.txnTimeStamp = txnTimeStamp;
        this.status = status;
        this.customerId = customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public int getId() {
        return id;
    }

    public String getTxnCountry() {
        return txnCountry;
    }

    public LocalDateTime getTxnTimeStamp() {
        return txnTimeStamp;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTxnTimeStamp(LocalDateTime txnTimeStamp) {
        this.txnTimeStamp = txnTimeStamp;
    }

    public void setTxnCountry(String txnCountry) {
        this.txnCountry = txnCountry;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
}
