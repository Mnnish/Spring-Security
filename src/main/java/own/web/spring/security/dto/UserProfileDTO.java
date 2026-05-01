package own.web.spring.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDTO {
	private String userName;
	private String firstName;
	private String lastName;
	private String Email;
	private String DOB;
	private String userRole;

}

