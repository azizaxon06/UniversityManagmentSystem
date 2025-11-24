package com.example.UniversityManagmentSystem.dto;

import com.example.UniversityManagmentSystem.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String middleName;
    private String phone;
    private String email;
    private String address;
    private String username;
    private Role role;
    private Long groupId;
    private String password;
}

