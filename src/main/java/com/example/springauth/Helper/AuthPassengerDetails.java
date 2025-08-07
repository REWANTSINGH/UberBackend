package com.example.springauth.Helper;

import com.example.springauth.Models.Passenger;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


//why we need this class?
//bcoz spring security works on UserDetails polymorphic type for authentication

public class AuthPassengerDetails extends Passenger implements UserDetails {
    private String username;
    private String password;

    public  AuthPassengerDetails(Passenger passenger) {
        this.username = passenger.getName();
        this.password = passenger.getPassword();

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getUsername() {
        return this.username;
    }


    //below set of methods are not of much concern
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
