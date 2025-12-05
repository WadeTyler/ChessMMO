package net.tylerwade.arenaservice.game;

import lombok.RequiredArgsConstructor;
import net.tylerwade.arenaservice.queue.QueuedPlayer;
import net.tylerwade.arenaservice.user.User;
import net.tylerwade.arenaservice.user.UserService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GameService {

	private final GameRepository gameRepository;
	private final SimpMessagingTemplate messagingTemplate;
	private final UserService userService;

	@Transactional
	public void createGame(QueuedPlayer queuePlayerOne, QueuedPlayer queuePlayerTwo) {
		Game game = Game.builder()
				.id(UUID.randomUUID())
				.playerOne(buildGamePlayer(queuePlayerOne, Game.Team.WHITE))
				.playerTwo(buildGamePlayer(queuePlayerTwo, Game.Team.BLACK))
				.createdAt(LocalDateTime.now())
				.status(Game.Status.PENDING)
				.build();

		gameRepository.save(game);
		loadGameAndPlayers(game);
	}

	private Game.Player buildGamePlayer(QueuedPlayer queuedPlayer, Game.Team team) {
		User user = userService.getUserById(queuedPlayer.getId());
		return Game.Player.builder()
				.user(user)
				.score(0)
				.isWinner(false)
				.team(team)
				.build();
	}

	@Transactional
	public void loadGameAndPlayers(Game game) {
		messagingTemplate.convertAndSendToUser(game.getPlayerOne().getUser().getId(), "/topic/arena/game-found", game);
		messagingTemplate.convertAndSendToUser(game.getPlayerTwo().getUser().getId(), "/topic/arena/game-found", game);
	}

}