package com.example.travelbooking.controller;

import com.example.travelbooking.model.RentalCar;
import com.example.travelbooking.model.SearchCriteria;
import com.example.travelbooking.service.RentalCarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
@Tag(name = "Rental Car Search", description = "Endpoints for searching rental cars")
public class RentalCarController {

    private final RentalCarService carService;

    @GetMapping("/search")
    @Operation(summary = "Search rental cars", description = "Retrieve available rental cars")
    public List<RentalCar> searchCars(@ModelAttribute SearchCriteria criteria) {
        return carService.searchCars(criteria);
    }
}