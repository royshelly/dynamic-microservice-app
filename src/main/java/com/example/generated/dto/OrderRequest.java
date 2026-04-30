package com.example.generated.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;




public class OrderRequest {



    @NotBlank(message = "orderId is mandatory")

    private String orderId;


    @NotBlank(message = "customerId is mandatory")

    private String customerId;


    @NotNull(message = "amount is mandatory")

    private Double amount;


    @NotBlank(message = "currency is mandatory")

    private String currency;


    @NotBlank(message = "notes is mandatory")

    private String notes;


    @NotBlank(message = "region is mandatory")

    private String region;



    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }


    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }


    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }


    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }


    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }


    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }


}
