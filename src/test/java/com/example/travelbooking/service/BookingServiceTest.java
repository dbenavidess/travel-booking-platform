package com.example.travelbooking.service;

import com.example.travelbooking.dto.BookingDTO;
import com.example.travelbooking.model.Booking;
import com.example.travelbooking.model.BookingType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
class BookingServiceTest {

    @Autowired
    private BookingService bookingService;

    @Test
    void testCreateAndGetBooking() {
        Booking booking = Booking.builder()
                .type(BookingType.FLIGHT)
                .itemId("FL123")
                .userId("u123")
                .totalAmount(500.0)
                .currency("USD")
                .build();

        BookingDTO saved = bookingService.createBookingDTO(booking);

        assertNotNull(saved.getId());
        Booking fetched = bookingService.getBookingById(saved.getId());
        assertEquals("FL123", fetched.getItemId());
    }
}