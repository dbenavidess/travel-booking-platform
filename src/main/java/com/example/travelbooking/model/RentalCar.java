package com.example.travelbooking.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RentalCar {
    private String carId;
    private String company;
    private String model;
    private String type; // SUV, Sedan, etc.
    private double pricePerDay;
    private String currency;
}