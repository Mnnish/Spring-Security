package own.web.spring.security.util;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import own.web.spring.security.entity.User;


public class SecurityUtils {

	public static User getCurrentUser() {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			return (User) principal;
		}
		return null;
	}

	public static String getRole() {
		return getCurrentUser().getAuthorities().iterator().next().getAuthority();
	}
}
