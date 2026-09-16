package com.example.event_ticket_booking.mapper;


import com.example.event_ticket_booking.dto.CreateUserRequestDto;
import com.example.event_ticket_booking.dto.CreateUserResponseDto;
import com.example.event_ticket_booking.dto.UpdateUserResponseDto;
import com.example.event_ticket_booking.entity.User;
import com.example.event_ticket_booking.service.UserService;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Create Request DTO → User Entity
    public User mapToUser(CreateUserRequestDto createUserRequestDto) {
        User user = new User();
        user.setEmail(createUserRequestDto.getEmail());
        user.setName(createUserRequestDto.getName());
        user.setDateOfBirth(createUserRequestDto.getDateOfBirth());
        user.setContactNumber(createUserRequestDto.getContactNumber());
        user.setAddress(createUserRequestDto.getAddress());

      return user;
    }

    // User Entity → Create Response DTO
    public CreateUserResponseDto mapToDto(User user) {

        CreateUserResponseDto createUserResponseDto = new CreateUserResponseDto();

        createUserResponseDto.setId(user.getId());
        createUserResponseDto.setEmail(user.getEmail());
        createUserResponseDto.setName(user.getName());
        createUserResponseDto.setDateOfBirth(user.getDateOfBirth());
        createUserResponseDto.setContactNumber(user.getContactNumber());
        createUserResponseDto.setAddress(user.getAddress());
        createUserResponseDto.setActive(user.isActive());

        return createUserResponseDto;

    }

    // User Entity → Update Response DTO
    public UpdateUserResponseDto mapToUpdateDto(User user) {

        UpdateUserResponseDto responseDto =
                new UpdateUserResponseDto();

        responseDto.setId(user.getId());
        responseDto.setName(user.getName());
        responseDto.setEmail(user.getEmail());
        responseDto.setDateOfBirth(user.getDateOfBirth());
        responseDto.setContactNumber(user.getContactNumber());
        responseDto.setAddress(user.getAddress());
        responseDto.setActive(user.isActive());

        return responseDto;
    }


}
