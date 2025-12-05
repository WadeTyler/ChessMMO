package net.tylerwade.arenaservice.arena;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ArenaController {

	private final ArenaService arenaService;

	@MessageMapping("/arena/join-queue")
	@SendToUser("/topic/arena/queue-joined")
	public String joinedQueue(@AuthenticationPrincipal JwtAuthenticationToken jwt) {
		String id = jwt.getName();
		arenaService.joinArenaQueue(id);
		return "User " + id + " joined the arena queue.";
	}

	@MessageMapping("/arena/leave-queue")
	@SendToUser("/topic/arena/queue-left")
	public String leaveQueue(@AuthenticationPrincipal JwtAuthenticationToken jwt) {
		String id = jwt.getName();
		arenaService.leaveArenaQueue(id);
		return "User " + id + " left the arena queue.";
	}

}