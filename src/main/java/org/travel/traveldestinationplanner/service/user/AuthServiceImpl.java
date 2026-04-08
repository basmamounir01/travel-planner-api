package org.travel.traveldestinationplanner.service.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.travel.traveldestinationplanner.model.dto.user.UserSignInRequest;
import org.travel.traveldestinationplanner.model.dto.user.UserSignUpRequest;
import org.travel.traveldestinationplanner.model.entity.user.Role;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;
import org.travel.traveldestinationplanner.repository.user.UserRepository;
import org.travel.traveldestinationplanner.security.JwtService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void signUp(UserSignUpRequest userSignUpRequest) {
        if(userRepository.existsByEmail(userSignUpRequest.getEmail())){
            throw new RuntimeException("Email already exists");
        }
        UserAccount userAccount = new UserAccount();
        userAccount.setEmail(userSignUpRequest.getEmail());
        userAccount.setFirstName(userSignUpRequest.getFirstName());
        userAccount.setLastName(userSignUpRequest.getLastName());
        userAccount.setPassword(passwordEncoder.encode(userSignUpRequest.getPassword()));
        userAccount.setPhoneNumber(String.valueOf(userSignUpRequest.getPhoneNumber()));
        userAccount.setRole(Role.USER);
        userAccount.setCreatedAt(LocalDateTime.now());
        userRepository.save(userAccount);
    }

    @Override
    public String signIn(UserSignInRequest userSignInRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                userSignInRequest.getEmail(), userSignInRequest.getPassword()
        ));
        var user =userRepository.findByEmail(userSignInRequest.getEmail()).orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
        return jwtService.generateToken(user);
    }
}
