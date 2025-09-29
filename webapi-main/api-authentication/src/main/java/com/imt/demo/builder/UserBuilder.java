package com.imt.demo.builder;

import com.imt.demo.dto.UserDto;
import com.imt.demo.model.Token;
import com.imt.demo.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserBuilder {
    private String name;
    private String password;

    public UserBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public UserBuilder setPassword(String password) {
        this.password = password;
        return this;
    }

    public User build() {
        return new User(name, password);
    }
}
