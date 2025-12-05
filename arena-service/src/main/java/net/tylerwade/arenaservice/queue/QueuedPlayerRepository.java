package net.tylerwade.arenaservice.queue;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QueuedPlayerRepository extends CrudRepository<QueuedPlayer, String> {

}