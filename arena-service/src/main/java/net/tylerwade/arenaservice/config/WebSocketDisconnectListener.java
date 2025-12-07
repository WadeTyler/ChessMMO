package net.tylerwade.arenaservice.config;

import lombok.RequiredArgsConstructor;
import net.tylerwade.arenaservice.queue.QueuedPlayerService;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
@RequiredArgsConstructor
public class WebSocketDisconnectListener implements ApplicationListener<SessionDisconnectEvent> {

	private final QueuedPlayerService queuedPlayerService;

	@Override
	public void onApplicationEvent(SessionDisconnectEvent event) {
		if (event.getUser() == null) {
			return;
		}

		String playerId = event.getUser().getName();
		queuedPlayerService.removePlayerFromQueue(playerId);
	}


}