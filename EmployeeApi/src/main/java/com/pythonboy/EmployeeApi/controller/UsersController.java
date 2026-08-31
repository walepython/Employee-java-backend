package com.pythonboy.EmployeeApi.controller;

import com.pythonboy.EmployeeApi.model.Users;
import com.pythonboy.EmployeeApi.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user/")
//@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173", "https://employee-java-frontend.vercel.app"})
public class UsersController {

     @Autowired
     private UsersService usersService;

     @PostMapping("register")
     public Users register(@RequestBody Users users){
         return usersService.register(users);
     }

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody Users user) {
        Users loggedInUser = usersService.login(user.getUserName(), user.getPassword());
        if (loggedInUser != null) {
            // ✅ Don't return the password in the response
            loggedInUser.setPassword(null); // Remove password before sending
            return ResponseEntity.ok(loggedInUser);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }
     @GetMapping("getusers")
    public List<Users> getUsers(){
         return usersService.getUsers();
     }
}
