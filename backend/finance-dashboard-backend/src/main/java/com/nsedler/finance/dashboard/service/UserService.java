package com.nsedler.finance.dashboard.service;

import com.nsedler.finance.dashboard.dto.RegisterUserDto;
import com.nsedler.finance.dashboard.dto.UpdateUserDto;
import com.nsedler.finance.dashboard.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {

    UserDto registerUser(RegisterUserDto registerUserDto);
    UserDto updateUser(Long id, UpdateUserDto updateUserDto);
    UserDto getUserById(Long id);
    UserDto getUserByEmail(String email);
    List<UserDto> getUserList();
    void deleteUser(Long id);
    UserDto changePassword(Long id, String oldPassword, String newPassword);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

}
