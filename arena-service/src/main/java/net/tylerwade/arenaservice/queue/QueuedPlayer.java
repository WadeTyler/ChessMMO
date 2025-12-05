package net.tylerwade.arenaservice.queue;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.time.LocalDateTime;

@RedisHash("queued_players")
@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class QueuedPlayer {

	@Id
	private String id;

	private LocalDateTime queuedAt;

}