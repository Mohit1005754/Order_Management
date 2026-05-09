package com.example.orderms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class OrderRequestDto {
	 @NotBlank(message = "Customer name is mandatory")
	    private String customerName;

	    @NotNull(message = "Amount is mandatory")
	    @Positive(message = "Amount must be greater than 0")
	    private Double amount;

	    public String getCustomerName() {
	        return customerName;
	    }

	    public void setCustomerName(String customerName) {
	        this.customerName = customerName;
	    }

	    public Double getAmount() {
	        return amount;
	    }

	    public void setAmount(Double amount) {
	        this.amount = amount;
	    }

}
