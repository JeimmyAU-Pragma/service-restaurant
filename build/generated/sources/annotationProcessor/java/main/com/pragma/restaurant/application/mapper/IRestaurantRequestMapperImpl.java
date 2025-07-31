package com.pragma.restaurant.application.mapper;

import com.pragma.restaurant.application.dto.request.RestaurantRequestDto;
import com.pragma.restaurant.domain.model.Restaurant;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-30T20:24:00-0500",
    comments = "version: 1.5.2.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-7.5.jar, environment: Java 17.0.15 (Microsoft)"
)
@Component
public class IRestaurantRequestMapperImpl implements IRestaurantRequestMapper {

    @Override
    public Restaurant toRestaurant(RestaurantRequestDto restaurantRequestDto) {
        if ( restaurantRequestDto == null ) {
            return null;
        }

        String name = null;
        String nit = null;
        String adress = null;
        String phoneNumber = null;
        String urlLogo = null;
        Long idOwner = null;

        name = restaurantRequestDto.getName();
        nit = restaurantRequestDto.getNit();
        adress = restaurantRequestDto.getAdress();
        phoneNumber = restaurantRequestDto.getPhoneNumber();
        urlLogo = restaurantRequestDto.getUrlLogo();
        idOwner = restaurantRequestDto.getIdOwner();

        Long idRestaurant = null;

        Restaurant restaurant = new Restaurant( idRestaurant, name, nit, adress, phoneNumber, urlLogo, idOwner );

        return restaurant;
    }
}
