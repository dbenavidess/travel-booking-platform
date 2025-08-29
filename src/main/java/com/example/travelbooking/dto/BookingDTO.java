package com.example.travelbooking.dto;

import com.example.travelbooking.model.BookingType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingDTO {
    private Long id;
    private BookingType type;
    private String itemId;
    private LocalDateTime bookingDate;
    private double totalAmount;
    private String currency;
}