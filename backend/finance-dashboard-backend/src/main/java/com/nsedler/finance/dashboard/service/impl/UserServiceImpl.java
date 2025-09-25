package com.nsedler.finance.dashboard.service.impl;

import com.nsedler.finance.dashboard.dto.RegisterUserDto;
import com.nsedler.finance.dashboard.dto.UpdateUserDto;
import com.nsedler.finance.dashboard.dto.UserDto;
import com.nsedler.finance.dashboard.entity.Users;
import com.nsedler.finance.dashboard.repository.UserRepository;
import com.nsedler.finance.dashboard.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDto registerUser(RegisterUserDto registerUserDto) {

        if(userRepository.findByUserEmail(registerUserDto.getUserEmail()).isEmpty()) {
            Users user = new Users();
            user.setUserName(registerUserDto.getUserName());
            user.setUserEmail(registerUserDto.getUserEmail());
            user.setUserPasswordHash(passwordEncoder.encode(registerUserDto.getUserPassword()));
            user.setUserRole("USER");

            Users saved = userRepository.save(user);

            return mapToDto(saved);
        }
        return null;
    }

    public UserDto updateUser(Long id, UpdateUserDto updateUserDto) {
        Users user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        return mapToDto(user);
    }

    public UserDto getUserById(Long id) {
        Users user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));


        return mapToDto(user);
    }

    public UserDto getUserByEmail(String email) {
        Users user = userRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("User with email not found"));
        return mapToDto(user);
    }

    public List<UserDto> getUserList() {
        List<Users> userList = userRepository.findAll();;
        return userList.stream().map(this::mapToDto).toList();
    }

    public void deleteUser(Long id) {
        userRepository.findById(id).ifPresent(userRepository::delete);
    }

    public UserDto changePassword(Long id, String oldPassword, String newPassword) {
        Users user = userRepository.findById((id))
                .orElseThrow(() -> new RuntimeException("No user found"));
        if(!passwordEncoder.matches(oldPassword, user.getUserPasswordHash())) {
            throw new RuntimeException("Old password is incorrect");
        }
        user.setUserPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        return mapToDto(user);
    }

    public boolean existsByEmail(String email) {
        return userRepository.findByUserEmail(email).isPresent();
    }

    public boolean existsByUsername(String username) {
        return userRepository.findByUserName(username).isPresent();
    }

    private UserDto mapToDto(Users users) {
        return new UserDto(
                users.getUserID(),
                users.getUserName(),
                users.getUserEmail(),
                users.getUserRole(),
                users.getCreatedDate()
        );
    }
}
