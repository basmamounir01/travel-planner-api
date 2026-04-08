package org.travel.traveldestinationplanner.controller.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.travel.traveldestinationplanner.mapper.user.Mapper;
import org.travel.traveldestinationplanner.model.dto.ApiResponse;
import org.travel.traveldestinationplanner.model.dto.user.UserResponseDTO;
import org.travel.traveldestinationplanner.model.entity.user.Role;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;
import org.travel.traveldestinationplanner.service.user.UserService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/role")
    public ResponseEntity<ApiResponse<String>> checkRole(@AuthenticationPrincipal UserAccount user) {
        String role = user.getRole().name();
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                200,
                "User role retrieved",
                role
        ));
    }

    @GetMapping
   public ResponseEntity<ApiResponse<List<UserResponseDTO>>> getAllUsers(){
        List<UserAccount> users = userService.getAllUsers();
        List<UserResponseDTO> userDtos =
                users.stream()
                .map(Mapper::toUserDto)
                .collect(Collectors.toList());
        ApiResponse<List<UserResponseDTO>> apiResponse = new ApiResponse<List<UserResponseDTO>>(
                true,
                userDtos.size(),
                "Users retrieved successfully",
                userDtos
        );
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUserById(@PathVariable Long userId){
        UserAccount userAccount = userService.getUserById(userId);
        UserResponseDTO userResponseDTO = Mapper.toUserDto(userAccount);
        ApiResponse<UserResponseDTO> apiResponse = new ApiResponse<UserResponseDTO>(
                true,
                1,
                "User retrieved successfully",
                userResponseDTO);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping(params = "email")
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUserByEmail(@RequestParam String email){
        UserAccount userAccount = userService.getUserByEmail(email);
        UserResponseDTO userResponseDTO = Mapper.toUserDto(userAccount);
        ApiResponse<UserResponseDTO> apiResponse = new ApiResponse<UserResponseDTO>(
                true,
                1,
                "User retrieved successfully",
                userResponseDTO);
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long userId){
        userService.deleteUser(userId);
        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "User with ID " + userId + " deleted successfully (Soft Delete)"));
    }

    @PutMapping(value = "/{userId}",params = "status")
    public ResponseEntity<ApiResponse<String>> setUserStatus(@PathVariable Long userId,@RequestParam boolean status){
        userService.setUserStatus(userId,status);
        return ResponseEntity.ok(
                new ApiResponse<>(true,status ? "User activate" : "User deactivate")
        );
    }

    @PatchMapping(value = "/{userId}",params = "role")
    public ResponseEntity<ApiResponse<String>> changeUserRole(@PathVariable Long userId,@RequestParam Role role){
        userService.changeUserRole(userId, role);
        return ResponseEntity.ok(new ApiResponse<>(true,  "Role updated to " + role));
    }

}
