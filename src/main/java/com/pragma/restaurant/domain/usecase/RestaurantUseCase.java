package com.pragma.restaurant.domain.usecase;

import com.pragma.restaurant.application.dto.external.UserResponseDto;
import com.pragma.restaurant.domain.api.IRestaurantServicePort;
import com.pragma.restaurant.domain.model.Restaurant;
import com.pragma.restaurant.domain.spi.IRestaurantPersistencePort;
import com.pragma.restaurant.domain.spi.IUserFeignPort;

import java.util.List;
import java.util.Optional;

public class RestaurantUseCase implements IRestaurantServicePort {

    private final IRestaurantPersistencePort restaurantPersistencePort;
    private  final IUserFeignPort userFeignPort;

    public RestaurantUseCase(IRestaurantPersistencePort restaurantPersistencePort, IUserFeignPort userFeignPort) {
        this.restaurantPersistencePort = restaurantPersistencePort;
        this.userFeignPort = userFeignPort;
    }
    @Override
    public boolean isOwner(Long idRestaurant, Long idOwner) {
        return restaurantPersistencePort.isOwner(idRestaurant, idOwner);
    }

    @Override
    public void deleteRestaurant(Long idRestaurant) {
        restaurantPersistencePort.deleteRestaurant(idRestaurant);
    }

    @Override
    public void saveRestaurant(Restaurant restaurant) {
        // Validaciones
        if (!restaurant.getPhoneNumber().matches("^\\+?\\d{1,13}$")) {
            throw new IllegalArgumentException("Teléfono inválido");
        }
        if (!restaurant.getNit().matches("\\d+")) {
            throw new IllegalArgumentException("NIT debe ser numérico");
        }
        if (restaurant.getName().matches("\\d+")) {
            throw new IllegalArgumentException("Nombre no puede ser solo números");
        }

        UserResponseDto user = userFeignPort.getUserById(restaurant.getIdOwner());
        if (!user.getRol().equals("PROPIETARIO")) {
            throw new RuntimeException("El usuario no tiene rol PROPIETARIO");
        }

        restaurantPersistencePort.saveRestaurant(restaurant);
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantPersistencePort.getAllRestaurants();
    }

    @Override
    public Optional<Restaurant> getRestaurantById(Long idRestaurant) {
        return restaurantPersistencePort.getRestaurantById(idRestaurant);
    }
}