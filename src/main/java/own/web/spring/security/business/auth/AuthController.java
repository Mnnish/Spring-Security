package own.web.spring.security.business.auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import own.web.spring.security.business.request.dto.AuthenticationRequestDTO;
import own.web.spring.security.business.response.dto.AuthenticationResponseDTO;
import own.web.spring.security.entity.TokenHistory;
import own.web.spring.security.entity.User;
import own.web.spring.security.jwt.security.AuthenticationService;
import own.web.spring.security.jwt.security.JwtService;
import own.web.spring.security.repository.TokenHistoryRepository;
import own.web.spring.security.util.SecurityUtils;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication Management ", description = "API for Login and Generate JWT Token")
public class AuthController {

	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

	@Autowired
	private JwtService jwtService;

	@Autowired
	private AuthenticationService authenticationService;

	@Autowired
	private TokenHistoryRepository tokenHistoryRepository;

	@PostMapping("/login")
	public ResponseEntity<AuthenticationResponseDTO> authenticateUser(
			@RequestBody AuthenticationRequestDTO authenticationRequest) {

		System.out.println("Authehr:->>>>>>>>>>>>>>>>" + authenticationRequest);

		logger.info("Authenticating user: {}", authenticationRequest.getUsername());

		User authenticatedUser = authenticationService.authenticate(authenticationRequest);
		String jwtToken = jwtService.generateToken(authenticatedUser);

		if (!jwtToken.isEmpty()) {
			AuthenticationResponseDTO responseDTO = new AuthenticationResponseDTO();
			responseDTO.setAccessToken(jwtToken);

			TokenHistory tokenHistory = new TokenHistory();
			tokenHistory.setToken(jwtToken);
			tokenHistory.setCreatedBy(authenticatedUser.getId());
			tokenHistory.setLogout(false); // false for active
			tokenHistoryRepository.save(tokenHistory);

			logger.info("User authenticated successfully: {}", authenticatedUser.getUsername());
			return ResponseEntity.ok(responseDTO);
		} else {
			logger.error("Invalid user request: {}", authenticationRequest.getUsername());
			throw new UsernameNotFoundException("Invalid user request!");
		}
	}

	@GetMapping("/logout")
	public ResponseEntity<?> logoutUser(@NonNull HttpServletRequest request) {
		String token = request.getHeader("Authorization").substring(7); // Remove 'Bearer ' prefix if present
		User currentUser = SecurityUtils.getCurrentUser();

		TokenHistory tokenHistory = tokenHistoryRepository.findByToken(token);
		if (tokenHistory != null) {
			tokenHistory.setLogout(true); // true for logged out
			tokenHistoryRepository.save(tokenHistory);

			logger.info("Token status updated to logged out for user ID: {}", currentUser.getId());
		} else {
			logger.warn("Token not found in TokenHistory: {}", token);
		}

		return ResponseEntity.ok("Logout successful");
	}

}
