package com.vsd.user_management;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class UserController {

    private String userName;
    private String email;

    public UserController(@Value("${user.email}") String email, @Value("${user.username}") String userName) {
        this.userName = userName;
        this.email = email;
    }


    @GetMapping("/hello")
    public String process() {
        return "Hello "+ userName +" "+ email;
    }
}
