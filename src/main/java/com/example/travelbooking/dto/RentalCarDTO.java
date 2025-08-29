package com.example.travelbooking.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RentalCarDTO {
    private String carId;
    private String company;
    private String model;
    private String type;
    private double pricePerDay;
    private String currency;
}