package com.example.travelbooking.service;

import com.example.travelbooking.client.ExpediaApiClient;
import com.example.travelbooking.model.Hotel;
import com.example.travelbooking.model.SearchCriteria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final ExpediaApiClient expediaApiClient;

    public List<Hotel> searchHotels(SearchCriteria criteria) {
        return expediaApiClient.searchHotels(criteria);
    }
}