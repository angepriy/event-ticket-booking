package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.dto.CreateUserRequestDto;
import com.example.event_ticket_booking.dto.CreateUserResponseDto;
import com.example.event_ticket_booking.dto.UpdateUserRequestDto;
import com.example.event_ticket_booking.dto.UpdateUserResponseDto;
import com.example.event_ticket_booking.entity.User;
import com.example.event_ticket_booking.exception.ResourceNotFoundException;
import com.example.event_ticket_booking.mapper.UserMapper;
import com.example.event_ticket_booking.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public CreateUserResponseDto createUser(CreateUserRequestDto request) {
        User user = userMapper.mapToUser(request);

        user.setActive(true);
        User savedUser = userRepository.save(user);

        return userMapper.mapToDto(savedUser);


    }

    @Override
    public List<CreateUserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(userMapper::mapToDto)
                .toList();
    }

    @Override
    public CreateUserResponseDto findUserById(Long id) {
        User user = userRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User with id " + id + " not found"
                ));

        return userMapper.mapToDto(user);
    }

    @Override
    public UpdateUserResponseDto updateUser(Long id, UpdateUserRequestDto request) {
        User existingUser = userRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with id " + id + " not found"
                        ));


        existingUser.setName(request.getName());
        existingUser.setDateOfBirth(request.getDateOfBirth());
        existingUser.setContactNumber(request.getContactNumber());
        existingUser.setEmail(request.getEmail());
        existingUser.setAddress(request.getAddress());
        User savedUser = userRepository.save(existingUser);

        UpdateUserResponseDto responseDto =
                userMapper.mapToUpdateDto(savedUser);

        responseDto.setMessage("User updated successfully");

        return responseDto;




    }
    @Override
    public void deleteUserById(Long id) {

        User userToBeDeleted = userRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with id " + id + " not found"
                        ));

        userRepository.delete(userToBeDeleted);
    }


}
