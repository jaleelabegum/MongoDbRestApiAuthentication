package com.example.MongoDbRestApiApplicationAuthentication.Service;

import com.example.MongoDbRestApiApplicationAuthentication.Models.User;
import com.example.MongoDbRestApiApplicationAuthentication.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public User create(User user) {
        return userRepo.save(user);
    }
}
