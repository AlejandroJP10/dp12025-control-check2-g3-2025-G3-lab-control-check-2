package es.us.dp1.chess.tournament.analysis;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface CommentaryRepository extends CrudRepository<Commentary, Integer> {
    Optional<Commentary> findById(Integer id);
    @Query("SELECT c FROM Commentary c WHERE c.match.id = :matchId")
    List<Commentary> findByMatchId(@Param("matchId") Integer matchId);
}
