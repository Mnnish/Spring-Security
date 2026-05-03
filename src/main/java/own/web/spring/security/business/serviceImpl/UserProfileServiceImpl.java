package own.web.spring.security.business.serviceImpl;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import own.web.spring.security.business.service.UserProfileService;
import own.web.spring.security.constants.UserRoleAndAuthority;
import own.web.spring.security.dto.UserProfileDTO;
import own.web.spring.security.entity.User;
import own.web.spring.security.util.SecurityUtils;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    @Override
    @Transactional
    public UserProfileDTO getCurrentUserProfile(User currenUser) {

		UserProfileDTO userProfile = new UserProfileDTO();
		String userRole = SecurityUtils.getRole();

		userProfile.setUserRole(userRole);
		userProfile.setUserName(currenUser.getUsername());
		userProfile.setLastName(currenUser.getLastName());
		userProfile.setFirstName(currenUser.getFirstName());
		userProfile.setEmail(currenUser.getEmail());
		userProfile.setDOB(null);


		switch (userRole) {
		case UserRoleAndAuthority.ROLE_ADMIN: {
			//
			break;
		}
		case UserRoleAndAuthority.ROLE_USER: {
		
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + userRole);
		}

		return userProfile;
	}

}
