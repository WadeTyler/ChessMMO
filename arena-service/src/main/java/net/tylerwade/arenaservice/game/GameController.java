package net.tylerwade.arenaservice.game;

import lombok.RequiredArgsConstructor;
import net.tylerwade.arenaservice.queue.QueuedPlayerService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class GameController {

	private final GameService gameService;
	private final QueuedPlayerService queuedPlayerService;

	@MessageMapping("/game/queue/join")
	@SendToUser("/topic/game/queue/join")
	public String joinedQueue(@AuthenticationPrincipal JwtAuthenticationToken jwt) {
		String id = jwt.getName();
		queuedPlayerService.addPlayerToQueue(id);
		return "User " + id + " joined the arena queue.";
	}

	@MessageMapping("/game/queue/leave")
	@SendToUser("/topic/game/queue/leave")
	public String leaveQueue(@AuthenticationPrincipal JwtAuthenticationToken jwt) {
		String id = jwt.getName();
		queuedPlayerService.removePlayerFromQueue(id);
		return "User " + id + " left the arena queue.";
	}
}