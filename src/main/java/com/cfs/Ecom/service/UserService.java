package com.cfs.Ecom.service;


import com.cfs.Ecom.model.User;
import com.cfs.Ecom.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public User registration(User user)
    {
        User newUser=userRepo.save(user);
        System.out.println("user added...");
        return newUser;
    }

    public User loginUser(String email,String password)
    {
        User user=userRepo.findByEmail(email);
        if (user!=null && user.getPassword().equals(password))
        {
            return user;
        }
        return null;
    }

    public List<User> getAllUsers()
    {
        return userRepo.findAll();
    }
}
