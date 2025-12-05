package net.tylerwade.arenaservice.queue;

import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QueuedPlayerService {

	private static final Logger log = LogManager.getLogger(QueuedPlayerService.class);
	private final QueuedPlayerRepository queuedPlayerRepository;

	@Transactional
	public void addPlayerToQueue(String id) {
		QueuedPlayer queuedPlayer = new QueuedPlayer(id, LocalDateTime.now());
		queuedPlayerRepository.save(queuedPlayer);
		log.info("Player {} added to the arena queue.", id);
	}

	@Transactional
	public void removePlayerFromQueue(String playerId) {
		queuedPlayerRepository.deleteById(playerId);
		log.info("Player {} removed from the arena queue.", playerId);
	}
}