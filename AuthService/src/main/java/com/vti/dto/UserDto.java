package com.vti.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class UserDto {


    private Short id;

    private String username;

    private String email;

    private String password;

    private String role;

    @JsonFormat(pattern = "yyyy-MM-dd")
	private Date created_at;


}
