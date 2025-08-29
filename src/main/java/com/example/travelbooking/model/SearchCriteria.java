package com.example.travelbooking.model;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SearchCriteria {
    // Common fields
    private String origin;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;

    // Extra options for different search types
    private int passengers;
    private int rooms;
    private String carType; // optional for rental cars
}