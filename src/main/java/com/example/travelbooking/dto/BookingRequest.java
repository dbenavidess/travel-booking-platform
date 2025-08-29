package com.example.travelbooking.dto;

import com.example.travelbooking.model.BookingType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequest {

    @NotNull(message = "Booking type is required")
    private BookingType type;

    @NotBlank(message = "Item ID is required")
    private String itemId;

    @NotBlank(message = "User ID is required")
    private String userId;

    @Min(value = 1, message = "Total amount must be at least 1")
    private double totalAmount;

    @NotBlank(message = "Currency is required")
    private String currency;
}