package com.pragma.restaurant.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestaurantRequestDto {
    private String name;
    private String nit;
    private String adress;
    private String phoneNumber;
    private String urlLogo;
    private Long idOwner;
}
