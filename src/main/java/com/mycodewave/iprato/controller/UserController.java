package com.mycodewave.iprato.controller;


import com.mycodewave.iprato.io.UserRequest;
import com.mycodewave.iprato.io.UserResponse;
import com.mycodewave.iprato.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    @CrossOrigin(origins = "http://localhost:5174")
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@RequestBody UserRequest request){
        return userService.registerUser(request);
    }
}
