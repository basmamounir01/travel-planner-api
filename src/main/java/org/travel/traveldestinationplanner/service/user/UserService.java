package org.travel.traveldestinationplanner.service.user;
import org.travel.traveldestinationplanner.model.entity.user.Role;
import org.travel.traveldestinationplanner.model.entity.user.UserAccount;

import java.util.List;

public interface UserService {
     List<UserAccount> getAllUsers();
     UserAccount getUserById(Long userId);
     UserAccount getUserByEmail(String email);
     void deleteUser(Long userId);
     void setUserStatus(Long userId,boolean status);
     void changeUserRole(Long userId, Role role);

}
