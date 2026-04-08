package org.travel.traveldestinationplanner.model.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserSignUpRequest {

    private String firstName;

    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    private String email;

    private String phoneNumber;

    @Size(min = 8,message = "Password must be at least 8 characters")
    @NotBlank(message = "Password is required")
    @Pattern(regexp = ".*\\d.*", message = "Password must contain at least one number")
    private String password;
}
