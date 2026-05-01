package own.web.spring.security.business.service;

import own.web.spring.security.dto.UserProfileDTO;
import own.web.spring.security.entity.User;

public interface UserProfileService {
    UserProfileDTO getCurrentUserProfile(User currenUser);
}

