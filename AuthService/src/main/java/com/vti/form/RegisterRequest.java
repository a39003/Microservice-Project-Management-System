package com.vti.form;

import com.vti.entity.RoleName;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Data
public class RegisterRequest {
    private Short id;
    private String username;
    private String email;
    private String password;
    private RoleName role;
}
