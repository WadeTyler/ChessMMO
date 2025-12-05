package net.tylerwade.arenaservice.game;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.tylerwade.arenaservice.user.User;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.time.LocalDateTime;
import java.util.UUID;

@RedisHash("game")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Game {

	@Id
	private UUID id;
	private Status status;
	private Player playerOne;
	private Player playerTwo;
	LocalDateTime createdAt;

	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	public static class Player {
		private User user;
		private int score;
		private boolean isWinner;
		private Team team;
	}

	public static enum Status {
		PENDING,
		IN_PROGRESS,
		COMPLETED
	}

	public enum Team {BLACK, WHITE}
}