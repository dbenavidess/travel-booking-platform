package com.example.travelbooking.controller;

import com.example.travelbooking.dto.BookingDTO;
import com.example.travelbooking.dto.BookingRequest;
import com.example.travelbooking.mapper.BookingMapper;
import com.example.travelbooking.model.Booking;
import com.example.travelbooking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "Bookings", description = "Endpoints for managing bookings")
public class BookingController {

    private final BookingService bookingService;
    private final BookingMapper bookingMapper;

    @PostMapping
    @Operation(summary = "Create booking", description = "Book a flight, hotel, or rental car")
    public BookingDTO createBooking(@RequestBody @Valid BookingRequest bookingRequest) {
        Booking booking = Booking.builder()
                .type(bookingRequest.getType())
                .itemId(bookingRequest.getItemId())
                .userId(bookingRequest.getUserId())
                .totalAmount(bookingRequest.getTotalAmount())
                .currency(bookingRequest.getCurrency())
                .build();

        return bookingService.createBookingDTO(booking);
    }

    @GetMapping("/{bookingId}")
    @Operation(summary = "Get booking by ID")
    public BookingDTO getBooking(@PathVariable Long bookingId) {
        Booking booking = bookingService.getBookingById(bookingId);
        return bookingMapper.toDTO(booking);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get bookings for a user")
    public List<BookingDTO> getBookingsForUser(@PathVariable String userId) {
        return bookingService.getBookingsForUser(userId);
    }
}