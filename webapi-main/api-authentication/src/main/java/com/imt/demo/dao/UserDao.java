package com.imt.demo.dao;

import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UserDao extends MongoRepository<User, UUID> {
    User findByName(String name);
    User findByNameAndPassword(String name, String password);
}
