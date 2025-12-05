package net.tylerwade.arenaservice.user;


import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.service.annotation.GetExchange;

public interface UserClient {

	@GetExchange("/api/users/{id}")
	User getUserById(@PathVariable("id") String id, @RequestHeader("Authorization") String authorization);

}