package com.pragma.restaurant.application.mapper;

import com.pragma.restaurant.application.dto.response.RestaurantResponseDto;
import com.pragma.restaurant.domain.model.Restaurant;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-30T20:24:00-0500",
    comments = "version: 1.5.2.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-7.5.jar, environment: Java 17.0.15 (Microsoft)"
)
@Component
public class IRestaurantResponseMapperImpl implements IRestaurantResponseMapper {

    @Override
    public RestaurantResponseDto toResponse(Restaurant restaurant) {
        if ( restaurant == null ) {
            return null;
        }

        RestaurantResponseDto restaurantResponseDto = new RestaurantResponseDto();

        restaurantResponseDto.setIdRestaurant( restaurant.getIdRestaurant() );
        restaurantResponseDto.setName( restaurant.getName() );
        restaurantResponseDto.setNit( restaurant.getNit() );
        restaurantResponseDto.setAdress( restaurant.getAdress() );
        restaurantResponseDto.setPhoneNumber( restaurant.getPhoneNumber() );
        restaurantResponseDto.setUrlLogo( restaurant.getUrlLogo() );
        restaurantResponseDto.setIdOwner( restaurant.getIdOwner() );

        return restaurantResponseDto;
    }

    @Override
    public List<RestaurantResponseDto> toResponseList(List<Restaurant> objectModelList) {
        if ( objectModelList == null ) {
            return null;
        }

        List<RestaurantResponseDto> list = new ArrayList<RestaurantResponseDto>( objectModelList.size() );
        for ( Restaurant restaurant : objectModelList ) {
            list.add( toResponse( restaurant ) );
        }

        return list;
    }
}
