package com.example.travelbooking.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HotelDTO {
    private String hotelId;
    private String name;
    private String location;
    private int starRating;
    private double pricePerNight;
    private String currency;
}