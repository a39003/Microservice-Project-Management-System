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


    // public UserDto() {
	// 	super();
	// 	// TODO Auto-generated constructor stub
	// }

    // public void setId(Short id) 
    // {
    //     this.id = id;
    // }

	// public Short getId() {
	// 	return id;
	// }

    //   public String getUsername() {
    //     return username;
    // }

    // public void setUsername(String username) {
    //     this.username = username;
    // }

    // public String getEmail() {
    //     return email;
    // }

    // public void setEmail(String email) {
    //     this.email = email;
    // }

    //     public String getPassword() {
    //     return password;
    // }

    // public void setPassword(String password) {
    //     this.password = password;
    // }

    // public String getRole() {
    //     return role;
    // }

    // public void setRole(String role) {
    //     this.role = role;
    // }

    // public Date getCreated_at() {
	// 	return created_at;
	// }
	// public void setCreated_at(Date created_at) {
	// 	this.created_at = created_at;
	// }


}
