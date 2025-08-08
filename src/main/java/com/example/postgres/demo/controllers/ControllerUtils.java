package com.example.postgres.demo.controllers;

import com.example.postgres.demo.entities.User;
import org.springframework.security.core.context.SecurityContextHolder;

public class ControllerUtils {
    static User getCurrentUser() {
        return (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
