package net.tylerwade.userservice.user;

import lombok.RequiredArgsConstructor;
import net.tylerwade.userservice.config.KeycloakProperties;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final Keycloak keycloak;
	private final KeycloakProperties keycloakProperties;

	@Transactional
	public User getUserById(String id) {
		// Attempt to find user in local database.
		Optional<User> userOpt = userRepository.findById(id);

		if (userOpt.isEmpty() || userOpt.get().getRefreshedAt().isBefore(LocalDateTime.now().minusMinutes(10))) {
			// If not found or stale, fetch from keycloak.
			User freshUser = fetchUserFromKeycloak(id);

			if (userOpt.isPresent()) {
				// Update existing user.
				User existingUser = userOpt.get();
				existingUser.setUsername(freshUser.getUsername());
				existingUser.setEmail(freshUser.getEmail());
				existingUser.setFirstName(freshUser.getFirstName());
				existingUser.setLastName(freshUser.getLastName());
				existingUser.setRefreshedAt(LocalDateTime.now());

				return userRepository.save(existingUser);
			} else {
				// Save new user.
				freshUser.setRefreshedAt(LocalDateTime.now());

				return userRepository.save(freshUser);
			}
		}

		return userOpt.get();
	}

	private User fetchUserFromKeycloak(String id) {
		UserRepresentation userRepresentation = keycloak.realm(keycloakProperties.realm())
				.users().get(id).toRepresentation();

		return User.builder()
				.id(userRepresentation.getId())
				.username(userRepresentation.getUsername())
				.email(userRepresentation.getEmail())
				.firstName(userRepresentation.getFirstName())
				.lastName(userRepresentation.getLastName())
				.createdAt(LocalDateTime.ofInstant(Instant.ofEpochSecond(userRepresentation.getCreatedTimestamp()), ZoneId.systemDefault())).build();
	}

	@Transactional
	public User updateUserFaction(String id, User.Guild guild) {
		User user = getUserById(id);
		user.setGuild(guild);
		return userRepository.save(user);
	}


}