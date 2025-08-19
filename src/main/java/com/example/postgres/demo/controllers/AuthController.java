package com.example.postgres.demo.controllers;

import com.example.postgres.demo.dto.AuthenticationResponse;
import com.example.postgres.demo.dto.SignUpUser;
import com.example.postgres.demo.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@Tag(name = "Auth operations")
public class AuthController {
    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(path = "signup")
    @Operation(description = "Sign up new user", responses =
    {
        @ApiResponse(responseCode = "200")
    })
    public void signup(@RequestBody SignUpUser dto) throws Exception {
        authService.signUp(dto);
    }

    @PostMapping(
        path = "signin",
        consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE, MediaType.MULTIPART_FORM_DATA_VALUE}
    )
    @Operation(description = "Sign in by login and password")
    public ResponseEntity<AuthenticationResponse> signin(
            @ModelAttribute SignUpUser dto) throws Exception {
        return ResponseEntity.ok(authService.signIn(dto));
    }
    
}
