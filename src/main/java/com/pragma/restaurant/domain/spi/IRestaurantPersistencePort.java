package com.pragma.restaurant.domain.spi;


import com.pragma.restaurant.domain.model.Restaurant;

import java.util.List;
import java.util.Optional;

public interface IRestaurantPersistencePort {
    Restaurant saveRestaurant(Restaurant restaurant);

    List<Restaurant> getAllRestaurants();

    boolean isOwner(Long idRestaurant, Long idOwner);

    void deleteRestaurant(Long idRestaurant);

    Optional<Restaurant> getRestaurantById(Long idRestaurant);
}