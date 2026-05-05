package com.example.demo.dto;

import lombok.Data;

@Data
public class JwtResponseDTO {
    private String token;
    private String type = "Bearer ";
    private String username;
    private  String role;

    public JwtResponseDTO(String token,String username,String role){
        this.token = token;
        this.username = username;
        this.role = role;
    }

}
