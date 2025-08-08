package com.example.postgres.demo.services;

import com.example.postgres.demo.dto.AuthenticationResponse;
import com.example.postgres.demo.dto.SignUpUser;
import com.example.postgres.demo.entities.User;
import com.example.postgres.demo.exceptions.BadRequestException;
import com.example.postgres.demo.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    
    public void signUp(SignUpUser dto) throws BadRequestException {
        if (ObjectUtils.isEmpty(dto.getUsername()))
            throw new BadRequestException("empty username");
        if (ObjectUtils.isEmpty(dto.getPassword()))
            throw new BadRequestException("empty password");
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new BadRequestException("username " + dto.getUsername() + " already exists");
        }

        var user = new User();
        user.setId(UUID.randomUUID());
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setCreatedAt(OffsetDateTime.now());
        userRepository.save(user);
    }

    public AuthenticationResponse signIn(SignUpUser dto) throws BadRequestException {
        if (ObjectUtils.isEmpty(dto.getUsername()))
            throw new BadRequestException("empty username");
        if (ObjectUtils.isEmpty(dto.getPassword()))
            throw new BadRequestException("empty password");

        var userOptional = userRepository.findByUsername(dto.getUsername());

        if (userOptional.isEmpty()) {
            throw new BadRequestException("wrong login or password");
        }

        var user = userOptional.get();
        if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BadRequestException("wrong login or password");
        }

        var accessToken = jwtService.generateToken(user);
        return new AuthenticationResponse(accessToken);
    }
}
