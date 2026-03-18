package com.example.hotel.HotelService.services;

import com.example.hotel.HotelService.entities.Hotel;

import java.util.List;

public interface HotelService {
    // Create
    Hotel create(Hotel hotel);

    // get all
    List<Hotel> getAll();

    // get single
    Hotel get(String id);
}
