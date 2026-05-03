package own.web.spring.security.controller;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import own.web.spring.security.business.service.UserProfileService;
import own.web.spring.security.constants.UserRoleAndAuthority;
import own.web.spring.security.dto.UserProfileDTO;
import own.web.spring.security.entity.User;
import own.web.spring.security.util.SecurityUtils;

@RestController
@RequestMapping("/userProfile")
@Tag(name = "User Profile Management API", description = "API for User Profile Management")
public class UserProfileController {
 
	private static final Logger logger = LoggerFactory.getLogger(UserProfileController.class);

	@Autowired
	private UserProfileService userProfileService;

	@Operation(summary = "Get Current User Profile", description = "Fetches current user profile!")
	@GetMapping
	@PreAuthorize(UserRoleAndAuthority.ROLE_ADMIN_AUTHORITY)
	public ResponseEntity<UserProfileDTO> getCurrentUserProfile() {
		User currenUser = SecurityUtils.getCurrentUser();
		logger.info("Fetches current user profile {}" + currenUser.getUsername());

		try {
			UserProfileDTO usProfile = userProfileService.getCurrentUserProfile(currenUser);
			logger.info("Successfully fetched current user profile {}" + currenUser.getUsername());
			return ResponseEntity.ok(usProfile);
		} catch (Exception e) {
			logger.error("Error fetching current user profile {}: {}", currenUser.getUsername(), e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

}
