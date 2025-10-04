package vn.hanh.springbootsproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;
import vn.hanh.springbootsproject.entity.UserInfo;
import vn.hanh.springbootsproject.service.UserService;

@RestController
@RequestMapping("/user")
@EnableMethodSecurity
public class CustomerController {

    private final UserService userService;

    public CustomerController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/new")
    public String addUser(@RequestBody UserInfo user) {
        return userService.addUser(user);
    }

    @GetMapping("/hello")
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Hello is guest");
    }
}
