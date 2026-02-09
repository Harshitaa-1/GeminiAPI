package com.example.demo.Controller;

import com.example.demo.Model.UserModel;
import com.example.demo.Service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private UserService service;
    public UserController(UserService service){
        this.service=service;
    }

    @PostMapping("/create-request")
    public UserModel createRequest(UserModel userRequest){
        return service.createRequest(userRequest);
    }


}
