package com.example.event_ticket_booking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Setter
@Getter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private LocalDate dateOfBirth;
    private String contactNumber;
    private String address;
    private boolean active;
    @Enumerated(EnumType.STRING)
    private Role role;




}


