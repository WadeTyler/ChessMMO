package net.tylerwade.userservice.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;

	@GetMapping("/auth")
	@ResponseStatus(HttpStatus.OK)
	public User getAuthenticatedUser(@AuthenticationPrincipal Jwt jwt) {
		System.out.println("JWT Claims: " + jwt.getClaims());
		return userService.getUserById(jwt.getSubject());
	}

	@PutMapping("/auth/guild")
	@ResponseStatus(HttpStatus.OK)
	public User updateAuthenticatedUserFaction(@AuthenticationPrincipal Jwt jwt,
											   @RequestParam("guild") User.Guild guild) {
		return userService.updateUserFaction(jwt.getSubject(), guild);
	}

}