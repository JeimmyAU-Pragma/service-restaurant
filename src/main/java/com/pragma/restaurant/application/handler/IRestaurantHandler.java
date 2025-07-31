package com.pragma.restaurant.application.handler;

import com.pragma.restaurant.application.dto.request.RestaurantRequestDto;
import com.pragma.restaurant.application.dto.response.RestaurantResponseDto;

import java.util.List;

public interface IRestaurantHandler {

    void saveRestaurant(RestaurantRequestDto restaurantRequestDto);

    List<RestaurantResponseDto> getAllRestaurants();

    boolean isOwner(Long idRestaurant, Long idOwner);

    void deleteRestaurant(Long idRestaurant);
}