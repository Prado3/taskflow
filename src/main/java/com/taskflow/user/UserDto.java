package com.taskflow.user;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String username;
    private String email;
}
