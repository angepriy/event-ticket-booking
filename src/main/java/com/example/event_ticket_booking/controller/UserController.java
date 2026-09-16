package com.example.event_ticket_booking.controller;


import com.example.event_ticket_booking.dto.CreateUserRequestDto;
import com.example.event_ticket_booking.dto.CreateUserResponseDto;
import com.example.event_ticket_booking.dto.UpdateUserRequestDto;
import com.example.event_ticket_booking.dto.UpdateUserResponseDto;
import com.example.event_ticket_booking.entity.User;
import com.example.event_ticket_booking.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public  UserController(UserService userService) {
        this.userService = userService;

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateUserResponseDto createUser(
            @Valid @RequestBody CreateUserRequestDto request
    ){
        return userService.createUser(request);
    }

    @GetMapping
    public ResponseEntity<List<CreateUserResponseDto>> getAllUsers() {

        List<CreateUserResponseDto> users =
                userService.getAllUsers();

        return ResponseEntity.ok(users);
    }

    // Get User By ID
    @GetMapping("/{id}")
    public ResponseEntity<CreateUserResponseDto> getUserById(
            @PathVariable Long id) {

        CreateUserResponseDto user =
                userService.findUserById(id);

        return ResponseEntity.ok(user);
    }

    // Update User
    @PutMapping("/{id}")
    public ResponseEntity<UpdateUserResponseDto> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequestDto request) {

        UpdateUserResponseDto updatedUser =
                userService.updateUser(id, request);

        return ResponseEntity.ok(updatedUser);
    }

    // Delete User
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id) {

        userService.deleteUserById(id);

        return ResponseEntity.ok("User deleted successfully");
    }
}
