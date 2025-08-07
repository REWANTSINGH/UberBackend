package com.example.springauth.Controllers;


import com.example.springauth.Dto.PassengerDto;
import com.example.springauth.Dto.PassengerSignupRequestDto;
import com.example.springauth.Services.AuthServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private AuthServices authServices;

    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public AuthController(AuthServices authServices, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.authServices = authServices;
    }

    @PostMapping("/signup/passenger")
    public ResponseEntity<PassengerDto> signUp(@RequestBody PassengerSignupRequestDto passengerSignupRequestDto){
        PassengerDto response=authServices.signupPassenger(passengerSignupRequestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/signin/passenger")
    public ResponseEntity<?> signIn() {

        return new ResponseEntity<>(10, HttpStatus.CREATED);
    }
}
