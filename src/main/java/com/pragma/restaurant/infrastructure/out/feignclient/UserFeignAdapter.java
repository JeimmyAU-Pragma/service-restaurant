package com.pragma.restaurant.infrastructure.out.feignclient;

import com.pragma.restaurant.application.dto.external.UserResponseDto;
import com.pragma.restaurant.domain.spi.IUserFeignPort;
import org.springframework.stereotype.Component;

@Component
public class UserFeignAdapter implements IUserFeignPort {

    private final UserClient userClient;

    public UserFeignAdapter(UserClient userClient) {
        this.userClient = userClient;
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        return userClient.getUserById(id);
    }
}
