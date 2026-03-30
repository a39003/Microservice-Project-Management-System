package com.vti.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class UserFormForCreating {
    
 	@NotBlank(message = "Username không được để trống")
	@Size(min = 3, max = 20, message = "Username không hợp lệ")
    private String username;


    @NotBlank(message = "Email không được để trống")
	@Email(message = "Email không hợp lệ")
    private String email;

    @NotNull(message = "Password không được để trống")
    private String password;

   
}
