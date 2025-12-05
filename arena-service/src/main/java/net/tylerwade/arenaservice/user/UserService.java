package net.tylerwade.arenaservice.user;

import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserClient userClient;
	private final Keycloak keycloak;

	public User getUserById(String id) {
		String bearerToken = "Bearer " + keycloak.tokenManager().getAccessTokenString();
		return userClient.getUserById(id, bearerToken);
	}
}