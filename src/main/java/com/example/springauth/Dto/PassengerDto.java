package com.example.springauth.Dto;


import com.example.springauth.Models.Passenger;
import lombok.*;
import org.springframework.stereotype.Controller;

import java.util.Date;

@Controller
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassengerDto {

    private String id;
    private String email;
    private String phoneNumber;
    private String password;
//    private String licenseNumber;
    private Date createdAt;

    public static PassengerDto from(Passenger p){
        PassengerDto result=PassengerDto.builder()
                .id(p.getId().toString())
                .email(p.getEmail())
                .phoneNumber(p.getPhoneNumber())
                .password(p.getPassword())
                .createdAt(p.getCreatedAt())
                .build();

        return result;
    }
}
