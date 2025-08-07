package com.example.springauth.Services;

import com.example.springauth.Dto.PassengerDto;
import com.example.springauth.Dto.PassengerSignupRequestDto;
import com.example.springauth.Models.Passenger;
import com.example.springauth.Repository.PassengerRepo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServices {

    private final PassengerRepo passengerRepo;

    private final BCryptPasswordEncoder passwordEncoder;

    public AuthServices(PassengerRepo passengerRepo, BCryptPasswordEncoder passwordEncoder) {
        this.passengerRepo = passengerRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public PassengerDto signupPassenger(PassengerSignupRequestDto passengerSignupRequestDto) {
        Passenger passenger = Passenger.builder()
                .email(passengerSignupRequestDto.getEmail())
                .name(passengerSignupRequestDto.getName())
                .phoneNumber(passengerSignupRequestDto.getPhoneNumber())
                .password(passwordEncoder.encode(passengerSignupRequestDto.getPassword())) // Ensure to hash the password in a real application
                .build();

        Passenger newPassenger = passengerRepo.save(passenger);

        return PassengerDto.from(newPassenger); // Return the saved passenger details
    }
}
