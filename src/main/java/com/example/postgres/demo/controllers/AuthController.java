package com.example.postgres.demo.controllers;

import com.example.postgres.demo.dto.SignUpUser;
import com.example.postgres.demo.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {
    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "signup")
    public ResponseEntity signup(@RequestBody SignUpUser dto) throws Exception {
        authService.signUp(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "signin")
    public ResponseEntity signin(@RequestBody SignUpUser dto) throws Exception {

        return ResponseEntity.ok(authService.signIn(dto));
    }
    
}
