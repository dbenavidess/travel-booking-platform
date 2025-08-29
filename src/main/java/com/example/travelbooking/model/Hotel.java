package com.example.travelbooking.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Hotel {
    private String hotelId;
    private String name;
    private String location;
    private int starRating;
    private double pricePerNight;
    private String currency;
}