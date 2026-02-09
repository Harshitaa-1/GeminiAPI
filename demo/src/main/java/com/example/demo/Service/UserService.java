package com.example.demo.Service;

import com.example.demo.Model.UserModel;
import com.example.demo.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository repository;
    public UserService(UserRepository repository){
        this.repository=repository;
    }

    //CREATE
    public UserModel createRequest(UserModel req){

        req.setResponse(null);
        UserModel savedRequest = repository.save(req);
        String hardcodedResponse=
                "This is a hardcoded response.AI integration coming soon.";
        savedRequest.setResponse(hardcodedResponse);

        UserModel finalSaved=repository.save(savedRequest);

        return finalSaved;

    }


}
