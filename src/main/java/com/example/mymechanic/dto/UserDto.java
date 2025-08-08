package com.example.mymechanic.dto;

import com.example.mymechanic.annotation.ValidRoleName;
import com.example.mymechanic.dto.RoleDto;
import jakarta.validation.constraints.*;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

    @NotBlank(message = "Username is required")
    private String username;
    @NotBlank(message = "Password is required")
    @jakarta.validation.constraints.Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$",
            message = "Password must be at least 8 characters long," +
                    " contain one uppercase letter" +
                    ", one lowercase letter, one number, and one special character"
    )
    @Size(min = 8)
    private String password;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "lastname is required")
    private String lastname;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotNull(message = "Phone number cannot be null")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
    private String phone;

    @NotBlank(message = "Address cannot be blank")
    private String address;
    @ValidRoleName
    private RoleDto role;


}
