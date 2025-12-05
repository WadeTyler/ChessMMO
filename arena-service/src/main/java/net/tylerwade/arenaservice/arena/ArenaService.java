package net.tylerwade.arenaservice.arena;

import lombok.RequiredArgsConstructor;
import net.tylerwade.arenaservice.queue.QueuedPlayerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ArenaService {

	private final QueuedPlayerService queuedPlayerService;

	@Transactional
	public void joinArenaQueue(String playerId) {
		queuedPlayerService.addPlayerToQueue(playerId);
	}

	@Transactional
	public void leaveArenaQueue(String playerId) {
		queuedPlayerService.removePlayerFromQueue(playerId);
	}

}