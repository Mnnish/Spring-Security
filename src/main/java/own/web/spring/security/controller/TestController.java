package own.web.spring.security.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/test")
@Tag(name = "User Profile Management API", description = "API for User Profile Management")
public class TestController {
	
	@GetMapping("/public/hello")
	@Operation(summary = "Public Hello Endpoint", description = "Returns a simple hello message")
	public ResponseEntity<String> publicHello() {
	    return ResponseEntity.ok("Hello from public endpoint!");
	}

}
