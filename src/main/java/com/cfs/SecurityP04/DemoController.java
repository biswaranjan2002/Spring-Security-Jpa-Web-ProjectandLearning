package com.cfs.SecurityP04;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DemoController {

    @Autowired
    private userService service;

    @GetMapping("/addUsers")
    public String addUser(@RequestBody UserListRequest request) {
        service.saveUsers(request.getUsers());
        return "Users added successfully";
    }

    @GetMapping("/public")
    public String publicMethod(){
        return "This is a public method";
    }

    @GetMapping("/admin")
    public String adminMethod(){
        return "This is a admin method";
    }

    @GetMapping("/user")
    public String userMethod(){
        return "This is a user method";
    }
}
