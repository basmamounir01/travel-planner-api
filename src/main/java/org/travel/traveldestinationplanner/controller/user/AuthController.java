package org.travel.traveldestinationplanner.controller.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.travel.traveldestinationplanner.model.dto.ApiResponse;
import org.travel.traveldestinationplanner.model.dto.user.UserSignInRequest;
import org.travel.traveldestinationplanner.model.dto.user.UserSignUpRequest;
import org.travel.traveldestinationplanner.service.user.AuthService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> registerUser(@Valid @RequestBody UserSignUpRequest userSignUpRequest) {
        authService.signUp(userSignUpRequest);
        return ResponseEntity.ok(new ApiResponse<>(true, "User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> loginUser(@Valid @RequestBody UserSignInRequest userSignInRequest) {
        String token = authService.signIn(userSignInRequest);
        return ResponseEntity.ok(new ApiResponse<>(true, 0 ,"User logged in successfully",token));
    }
}
