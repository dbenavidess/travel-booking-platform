package com.example.travelbooking.controller;

import com.example.travelbooking.model.Flight;
import com.example.travelbooking.model.SearchCriteria;
import com.example.travelbooking.service.FlightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
@Tag(name = "Flight Search", description = "Endpoints for searching flights")
public class FlightController {

    private final FlightService flightService;

    @GetMapping("/search")
    @Operation(summary = "Search flights", description = "Retrieve available flights based on search criteria")
    public List<Flight> searchFlights(@ModelAttribute SearchCriteria criteria) {
        return flightService.searchFlights(criteria);
    }
}