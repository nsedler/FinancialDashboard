package com.nsedler.finance.dashboard.controller;

import com.nsedler.finance.dashboard.dto.RegisterUserDto;
import com.nsedler.finance.dashboard.dto.UpdatePasswordDto;
import com.nsedler.finance.dashboard.dto.UpdateUserDto;
import com.nsedler.finance.dashboard.dto.UserDto;
import com.nsedler.finance.dashboard.repository.UserRepository;
import com.nsedler.finance.dashboard.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService,
                          UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @PostMapping()
    public ResponseEntity<UserDto> RegisterUser(@RequestBody RegisterUserDto userDto) {
        UserDto newUserDto = userService.registerUser(userDto);
        return ResponseEntity.ok(newUserDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UserDto> UpdateUser(@PathVariable Long id, @RequestBody UpdateUserDto userDto) {
        UserDto newUserDto = userService.updateUser(id, userDto);
        return ResponseEntity.ok(newUserDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> GetById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto> GetByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> GetAllUsers() {
        return ResponseEntity.ok(userService.getUserList());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> DeleteUser(@PathVariable Long id) {
        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/update-password")
    public ResponseEntity<UserDto> ChangePassword(@PathVariable Long id, @RequestBody UpdatePasswordDto updatePasswordDto) {
        UserDto user = userService.changePassword(id, updatePasswordDto.getOldPassword(), updatePasswordDto.getNewPassword());
        return ResponseEntity.ok(user);
    }

}
