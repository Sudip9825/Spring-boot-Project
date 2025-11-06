package com.sudip.vector.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class RegisterUserRequest {
    @NotBlank(message = "Firstname cannot be black")
    private String firstName;

    @NotBlank(message = "Lastname cannot be black")
    private String lastName;
 @NotBlank
 private String username;
    @NotBlank(message = "email cannot be black")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password cannot be blank")
//    @Pattern(
//            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,20}$",
//            message = "Password must be 8–20 chars long, include upper/lowercase, number, and special character"
//    )
    private String password;
    @Pattern(regexp = "^(97|98)\\d{8}$", message = "Phone number must be 10 digits and start with 97 or 98")
    private String phone;

}
