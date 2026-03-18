package com.example.rating.services;

import com.example.rating.entities.Rating;

import java.util.List;

public interface RatingService {
    // create
    Rating create(Rating rating);

    // get all ratings
    List<Rating> getRatings();

    // get allRatings by userId
    List<Rating> getRatingsByUserId(String userId);

    // get all by hotel
    List<Rating> getRatingsByHotelId(String hotelId);
}
