package vn.hanh.springbootsproject.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.hanh.springbootsproject.service.UserService;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;


}
