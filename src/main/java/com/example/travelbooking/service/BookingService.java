package com.example.travelbooking.service;

import com.example.travelbooking.dto.BookingDTO;
import com.example.travelbooking.exception.ResourceNotFoundException;
import com.example.travelbooking.mapper.BookingMapper;
import com.example.travelbooking.model.Booking;
import com.example.travelbooking.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;

    public BookingDTO createBookingDTO(Booking booking) {
        Booking saved = bookingRepository.save(booking);
        return bookingMapper.toDTO(saved);
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + id));
    }
    
    

    public List<BookingDTO> getBookingsForUser(String userId) {
        return bookingRepository.findByUserId(userId).stream().map(bookingMapper::toDTO).toList();
    }
}