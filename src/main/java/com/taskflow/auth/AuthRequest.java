package com.taskflow.auth;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
