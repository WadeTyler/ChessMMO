package net.tylerwade.arenaservice.queue;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Locale;
import java.util.Optional;

@Repository
public interface QueuedPlayerRepository extends CrudRepository<QueuedPlayer, String> {

	Optional<QueuedPlayer> findFirstByOrderByQueuedAtAsc();

}