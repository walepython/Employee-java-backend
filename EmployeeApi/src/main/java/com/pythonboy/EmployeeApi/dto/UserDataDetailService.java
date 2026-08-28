package com.pythonboy.EmployeeApi.dto;

import com.pythonboy.EmployeeApi.model.Users;
import com.pythonboy.EmployeeApi.repository.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDataDetailService implements UserDetailsService {

    @Autowired
    UsersRepo usersRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = usersRepo.findByUserName(username);
        System.out.println("Database role = " + user.getRole());
        if(user == null){

            throw new UsernameNotFoundException("UserInfo not Found");

        }

        return new UserDataDetails(user);
    }
}
