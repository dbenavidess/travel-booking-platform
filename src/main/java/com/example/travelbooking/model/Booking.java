package com.example.travelbooking.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private BookingType type;

    private String itemId; // FlightId, HotelId, CarId

    @Column(nullable = false)
    private String userId;

    private LocalDateTime bookingDate;
    private double totalAmount;
    private String currency;
}