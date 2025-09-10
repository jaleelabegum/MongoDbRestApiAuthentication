package com.example.MongoDbRestApiApplicationAuthentication.Repository;

import com.example.MongoDbRestApiApplicationAuthentication.Models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User,Integer> {


    @Query("{ 'email' : ?0 }")
    Optional<User> findByUserEmail(String email);


}
