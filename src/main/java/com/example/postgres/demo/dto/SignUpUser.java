package com.example.postgres.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "User Data Transfer Object")
public class SignUpUser {
    @Schema(
            description = "Username",
            example = "johndoe",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String username;
    @Schema(
            description = "Password",
            example = "3495823rfhsdfsrf09r11",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String password;
}
