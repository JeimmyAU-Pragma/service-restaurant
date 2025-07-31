package com.pragma.restaurant.domain.spi;


import com.pragma.restaurant.application.dto.external.UserResponseDto;

public interface IUserFeignPort {
    UserResponseDto getUserById(Long id);
}
