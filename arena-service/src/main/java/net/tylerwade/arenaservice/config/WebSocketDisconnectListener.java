package net.tylerwade.arenaservice.config;

import lombok.RequiredArgsConstructor;
import net.tylerwade.arenaservice.arena.ArenaService;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
@RequiredArgsConstructor
public class WebSocketDisconnectListener implements ApplicationListener<SessionDisconnectEvent> {

	private final ArenaService arenaService;

	@Override
	public void onApplicationEvent(SessionDisconnectEvent event) {
		if (event.getUser() == null) {
			return;
		}

		String playerId = event.getUser().getName();
		arenaService.leaveArenaQueue(playerId);
	}


}