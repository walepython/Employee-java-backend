package com.pythonboy.EmployeeApi.dto;

import com.pythonboy.EmployeeApi.model.Users;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class UserDataDetails  implements UserDetails {

    private String userName;
    private String password;
    private List<GrantedAuthority> authorities;


    public UserDataDetails(Users user){// "ADMIN,USER"

        userName = user.getUserName();
        password = user.getPassword();
        // Convert roles to uppercase and trim whitespace
        String[] roles = user.getRole().split(",");
        authorities = Arrays.stream(roles)
                .map(String::trim)
                .map(String::toUpperCase)  // Convert to uppercase
                .map(role -> new SimpleGrantedAuthority(role))
                .collect(Collectors.toList());

        System.out.println("🔵 User: " + userName + " | Roles: " + authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return userName;
    }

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
