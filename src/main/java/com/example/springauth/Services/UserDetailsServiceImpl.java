package com.example.springauth.Services;

import com.example.springauth.Helper.AuthPassengerDetails;
import com.example.springauth.Models.Passenger;
import com.example.springauth.Repository.PassengerRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

public class UserDetailsServiceImpl implements UserDetailsService {

    private final PassengerRepo passengerRepo;


    public UserDetailsServiceImpl(PassengerRepo passengerRepo) {
        this.passengerRepo = passengerRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Passenger> passenger = passengerRepo.findPassengerByEmail(email);//bcoz email is unique identifier
        if(passenger.isPresent()){
            return new AuthPassengerDetails(passenger.get());
        }
        else{
            throw new UsernameNotFoundException("Cannot find passenger by given email "+email);
        }
    }
}
