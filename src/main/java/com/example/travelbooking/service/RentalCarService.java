package com.example.travelbooking.service;

import com.example.travelbooking.client.ExpediaApiClient;
import com.example.travelbooking.model.RentalCar;
import com.example.travelbooking.model.SearchCriteria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalCarService {

    private final ExpediaApiClient expediaApiClient;

    public List<RentalCar> searchCars(SearchCriteria criteria) {
        return expediaApiClient.searchCars(criteria);
    }
}