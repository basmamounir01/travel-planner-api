package org.travel.traveldestinationplanner.service.user;

import org.travel.traveldestinationplanner.model.dto.user.UserSignInRequest;
import org.travel.traveldestinationplanner.model.dto.user.UserSignUpRequest;

public interface AuthService {
    void signUp(UserSignUpRequest userSignUpRequest);
    String signIn(UserSignInRequest userSignInRequest);

}
