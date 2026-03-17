package com.humancloud.service;

import com.humancloud.DTO.AuthoDto;
import com.humancloud.DTO.UserDto;
import org.springframework.stereotype.Service;

import java.util.Map;


public interface UserService {
    public UserDto registerUser(UserDto dto);
    Map<String, Object> authenticateAndGenerateToken(AuthoDto authdto);

    UserDto getUserById(Long id);
    UserDto updateUser(Long id, UserDto dto);
    void deleteUser(Long id);

    UserDto searchUserByEmail(String email);
    void deactivateUser(Long id);
}
