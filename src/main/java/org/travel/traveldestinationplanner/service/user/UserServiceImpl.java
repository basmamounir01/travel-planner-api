package org.travel.traveldestinationplanner.service.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.travel.traveldestinationplanner.model.entity.user.Role;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;
import org.travel.traveldestinationplanner.repository.user.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserAccount> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserAccount getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
    }

    @Override
    public UserAccount getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
    }

    @Override
    @Transactional
    public void deleteUser(Long userId) {
        UserAccount userAccount = getUserById(userId);
        userAccount.setDeleted(true);
        userAccount.setActive(false);
        userRepository.save(userAccount);    }

    @Override
    public void setUserStatus(Long userId,boolean status) {
        UserAccount userAccount = getUserById(userId);
        userAccount.setActive(status);
        userRepository.save(userAccount);
    }

    @Override
    public void changeUserRole(Long userId, Role role) {
        UserAccount userAccount = getUserById(userId);
        userAccount.setRole(role);
        userRepository.save(userAccount);
    }
}
