package org.travel.traveldestinationplanner.model.dto.user;

import lombok.Data;
import org.travel.traveldestinationplanner.model.entity.user.Role;

@Data
public class UserResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
    private String phoneNumber;
    private boolean active;
}