package com.example.springauth.Dto;

import lombok.*;
import org.springframework.stereotype.Controller;

@Controller
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassengerSignupRequestDto {
    String email;
    String name;
    String phoneNumber;
    String password;
    String licenseNumber;

}
