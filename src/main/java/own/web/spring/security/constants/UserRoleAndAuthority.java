package own.web.spring.security.constants;

public class UserRoleAndAuthority {

    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_USER = "USER";

	public static final String ROLE_ADMIN_AUTHORITY = "hasAuthority('ADMIN')";
	public static final String ROLE_USER_AUTHORITY = "hasRole('USER')";
}