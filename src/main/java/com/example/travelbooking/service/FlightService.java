package com.example.travelbooking.service;

import com.example.travelbooking.client.ExpediaApiClient;
import com.example.travelbooking.model.Flight;
import com.example.travelbooking.model.SearchCriteria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final ExpediaApiClient expediaApiClient;

    public List<Flight> searchFlights(SearchCriteria criteria) {
        return expediaApiClient.searchFlights(criteria);
    }
}