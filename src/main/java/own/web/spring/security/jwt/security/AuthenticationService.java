package own.web.spring.security.jwt.security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import own.web.spring.security.business.request.dto.AuthenticationRequestDTO;
import own.web.spring.security.entity.User;
import own.web.spring.security.repository.UserRepository;

@Service
public class AuthenticationService {
	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final AuthenticationManager authenticationManager;

	public AuthenticationService(UserRepository userRepository, AuthenticationManager authenticationManager,
			PasswordEncoder passwordEncoder) {
		this.authenticationManager = authenticationManager;
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

//    public User signup(RegisterUserDto input) {
//        User user = new User()
//                .setFullName(input.getFullName())
//                .setEmail(input.getEmail())
//                .setPassword(passwordEncoder.encode(input.getPassword()));
//
//        return userRepository.save(user);
//    }

	public User authenticate(AuthenticationRequestDTO auRequestDTO) {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(auRequestDTO.getUsername(), auRequestDTO.getPassword()));

		return userRepository.findByUsername(auRequestDTO.getUsername()).orElseThrow();
	}

}

