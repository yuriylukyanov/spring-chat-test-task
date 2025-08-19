package com.example.postgres.demo.controllers;

import com.example.postgres.demo.dto.SetLocationDTO;
import com.example.postgres.demo.services.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
@SecurityRequirement(name = "bearer-token")
@Tag(name = "User operations")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(value = "setLocation")
    public void setLocation(@RequestBody SetLocationDTO dto) throws Exception {
        var user = ControllerUtils.getCurrentUser();
        userService.setLocation(dto, user);
    }
}
