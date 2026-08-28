package com.pythonboy.EmployeeApi.service;

import com.pythonboy.EmployeeApi.model.Users;
import com.pythonboy.EmployeeApi.repository.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersService {

    @Autowired
    private UsersRepo usersRepo;

    private BCryptPasswordEncoder bencoder = new BCryptPasswordEncoder(12);

    public Users register(Users users){
        users.setPassword(bencoder.encode(users.getPassword()));
        return usersRepo.save(users);
    }
    public Users login(String username, String password) {
        Users user = usersRepo.findByUserName(username);

        if (user != null && bencoder.matches(password, user.getPassword())) {
            return user; // login successful
        }

        return null; // login failed
    }

    public List<Users> getUsers(){
        return usersRepo.findAll();
    }
}
