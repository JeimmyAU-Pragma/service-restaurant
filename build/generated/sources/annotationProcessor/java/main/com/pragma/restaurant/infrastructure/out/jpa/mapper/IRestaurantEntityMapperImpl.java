package com.pragma.restaurant.infrastructure.out.jpa.mapper;

import com.pragma.restaurant.domain.model.Restaurant;
import com.pragma.restaurant.infrastructure.out.jpa.entity.RestaurantEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-31T07:39:52-0500",
    comments = "version: 1.5.2.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-7.5.jar, environment: Java 17.0.15 (Microsoft)"
)
@Component
public class IRestaurantEntityMapperImpl implements IRestaurantEntityMapper {

    @Override
    public RestaurantEntity toEntity(Restaurant restaurant) {
        if ( restaurant == null ) {
            return null;
        }

        RestaurantEntity restaurantEntity = new RestaurantEntity();

        restaurantEntity.setIdRestaurant( restaurant.getIdRestaurant() );
        restaurantEntity.setName( restaurant.getName() );
        restaurantEntity.setNit( restaurant.getNit() );
        restaurantEntity.setAdress( restaurant.getAdress() );
        restaurantEntity.setPhoneNumber( restaurant.getPhoneNumber() );
        restaurantEntity.setUrlLogo( restaurant.getUrlLogo() );
        restaurantEntity.setIdOwner( restaurant.getIdOwner() );

        return restaurantEntity;
    }

    @Override
    public Restaurant toRestaurant(RestaurantEntity objectEntity) {
        if ( objectEntity == null ) {
            return null;
        }

        Long idRestaurant = null;
        String name = null;
        String nit = null;
        String adress = null;
        String phoneNumber = null;
        String urlLogo = null;
        Long idOwner = null;

        idRestaurant = objectEntity.getIdRestaurant();
        name = objectEntity.getName();
        nit = objectEntity.getNit();
        adress = objectEntity.getAdress();
        phoneNumber = objectEntity.getPhoneNumber();
        urlLogo = objectEntity.getUrlLogo();
        idOwner = objectEntity.getIdOwner();

        Restaurant restaurant = new Restaurant( idRestaurant, name, nit, adress, phoneNumber, urlLogo, idOwner );

        return restaurant;
    }

    @Override
    public List<Restaurant> toRestaurantList(List<RestaurantEntity> userEntityList) {
        if ( userEntityList == null ) {
            return null;
        }

        List<Restaurant> list = new ArrayList<Restaurant>( userEntityList.size() );
        for ( RestaurantEntity restaurantEntity : userEntityList ) {
            list.add( toRestaurant( restaurantEntity ) );
        }

        return list;
    }
}
