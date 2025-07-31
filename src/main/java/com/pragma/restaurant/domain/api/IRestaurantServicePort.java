package com.pragma.restaurant.domain.api;

import com.pragma.restaurant.domain.model.Restaurant;

import java.util.List;
import java.util.Optional;

public interface IRestaurantServicePort {

    void saveRestaurant(Restaurant restaurant);

    List<Restaurant> getAllRestaurants();

    Optional<Restaurant> getRestaurantById(Long idRestaurant);

    boolean isOwner(Long idRestaurant, Long idOwner);

    void deleteRestaurant(Long id);
}