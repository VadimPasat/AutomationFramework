package com.endava.automation.atf.builder;

import lombok.Getter;
import lombok.ToString;


//Immutable test user object created by UserBuilder.
//Represents a user with credentials for testing purposes.

@Getter
@ToString(exclude = "password")
public class TestUser {

    private final String username;
    private final String password;

    public TestUser(String username, String password) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        this.username = username;
        this.password = password;
    }


    //Create from Users enum for backward compatibility
    public static TestUser from(com.endava.automation.atf.constant.Users user) {
        return new TestUser(user.getUsername(), user.getPassword());
    }
}

