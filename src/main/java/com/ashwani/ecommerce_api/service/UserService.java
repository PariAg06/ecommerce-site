package com.ashwani.ecommerce_api.service;

import com.ashwani.ecommerce_api.dto.UserRequestDto;
import com.ashwani.ecommerce_api.dto.UserResponseDto;

import java.util.List;

public interface UserService {
    UserResponseDto createUser (UserRequestDto request);
    UserResponseDto authenticate(String email, String password);
    UserResponseDto getUserById (Long id);
    List<UserResponseDto> getAllUsers ();
    UserResponseDto updateUser (Long id, UserRequestDto request);
    void deleteUser (Long id);
}
