package com.example.travelbooking.controller;

import com.example.travelbooking.model.Hotel;
import com.example.travelbooking.model.SearchCriteria;
import com.example.travelbooking.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
@Tag(name = "Hotel Search", description = "Endpoints for searching hotels")
public class HotelController {

    private final HotelService hotelService;

    @GetMapping("/search")
    @Operation(summary = "Search hotels", description = "Retrieve available hotels based on search criteria")
    public List<Hotel> searchHotels(@ModelAttribute SearchCriteria criteria) {
        return hotelService.searchHotels(criteria);
    }
}