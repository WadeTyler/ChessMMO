package net.tylerwade.arenaservice.queue;

import lombok.RequiredArgsConstructor;
import net.tylerwade.arenaservice.game.GameService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QueuedPlayerService {

	private static final Logger log = LogManager.getLogger(QueuedPlayerService.class);
	private final QueuedPlayerRepository queuedPlayerRepository;
	private final GameService gameService;

	private boolean isMatchingPlayers = false;

	@Async
	@Transactional
	public void matchPlayers() {
		isMatchingPlayers = true;
		QueuedPlayer playerOne = null;
		QueuedPlayer playerTwo = null;

		try {
			log.info("Starting to match players in the arena queue.");
			while (queuedPlayerRepository.count() >= 2) {
				// Get the first player in the queue
				playerOne = queuedPlayerRepository.findFirstByOrderByQueuedAtAsc()
						.orElseThrow(() -> new IllegalStateException("No players in queue."));

				removePlayerFromQueue(playerOne.getId());

				// Get the second player in the queue
				playerTwo = queuedPlayerRepository.findFirstByOrderByQueuedAtAsc()
						.orElseThrow(() -> new IllegalStateException("No second player in queue."));

				removePlayerFromQueue(playerTwo.getId());

				gameService.createGame(playerOne, playerTwo);
				log.info("Matched players {} and {} into a new game.", playerOne.getId(), playerTwo.getId());

				playerOne = null;
				playerTwo = null;
			}
		} catch (IllegalStateException | RestClientException e) {
			// If we run out of players in the queue, just log and exit
			log.info("Not enough players in the arena queue to match. Exiting matching process.");
			log.warn("Exception during player matching: ", e);
			if (playerOne != null) {
				addPlayerToQueue(playerOne.getId());
			}
			if (playerTwo != null) {
				addPlayerToQueue(playerTwo.getId());
			}
		} finally {
			isMatchingPlayers = false;
			if (queuedPlayerRepository.count() >= 2) {
				matchPlayers();
			} else {
				log.info("Player matching process completed.");
			}
		}
	}

	@Transactional
	public void addPlayerToQueue(String id) {
		QueuedPlayer queuedPlayer = new QueuedPlayer(id, LocalDateTime.now());
		queuedPlayerRepository.save(queuedPlayer);
		log.info("Player {} added to the arena queue.", id);
		if (!isMatchingPlayers) {
			matchPlayers();
		}
	}

	@Transactional
	public void removePlayerFromQueue(String playerId) {
		if (!queuedPlayerRepository.existsById(playerId)) {
			log.warn("Player {} not found in the arena queue.", playerId);
			return;
		}

		queuedPlayerRepository.deleteById(playerId);
		log.info("Player {} removed from the arena queue.", playerId);
	}

}