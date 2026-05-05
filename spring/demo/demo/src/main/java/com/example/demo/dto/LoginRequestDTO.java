package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDTO {

    @NotBlank(message = "username can't Empty")
    private String username;

    @NotBlank(message = "password can't Empty")
    private String password;

}
