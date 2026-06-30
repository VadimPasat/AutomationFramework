package com.endava.automation.atf.builder;

import com.endava.automation.atf.constant.Users;
import lombok.extern.log4j.Log4j2;


//Builder pattern for creating test user configurations.
//Provides a fluent API for user creation while maintaining flexibility.

@Log4j2
public class UserBuilder {

    private Users userTemplate;
    private String customUsername;
    private String customPassword;


    //Start building from a predefined user template
    public static UserBuilder fromTemplate(Users template) {
        UserBuilder builder = new UserBuilder();
        builder.userTemplate = template;
        return builder;
    }


    //Start building a completely custom user
    public static UserBuilder custom() {
        return new UserBuilder();
    }


    //Override the username
    public UserBuilder withUsername(String username) {
        this.customUsername = username;
        return this;
    }


    //Override the password
    public UserBuilder withPassword(String password) {
        this.customPassword = password;
        return this;
    }


    //Build and return the TestUser with final credentials
    public TestUser build() {
        String finalUsername;
        String finalPassword;

        if (userTemplate != null) {
            finalUsername = customUsername != null ? customUsername : userTemplate.getUsername();
            finalPassword = customPassword != null ? customPassword : userTemplate.getPassword();
        } else {
            if (customUsername == null || customPassword == null) {
                throw new IllegalStateException(
                        "Custom user requires both username and password to be set"
                );
            }
            finalUsername = customUsername;
            finalPassword = customPassword;
        }

        log.debug("Built TestUser with username: {}", finalUsername);
        return new TestUser(finalUsername, finalPassword);
    }


    //Quick build from Users enum - shorthand method
    public static TestUser build(Users user) {
        return fromTemplate(user).build();
    }
}

