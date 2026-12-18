package es.us.dp1.chess.tournament.analysis;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface EngineEvaluationRepository extends CrudRepository<EngineEvaluation, Integer> {
    Optional<EngineEvaluation> findById(Integer id);
    @Query("SELECT e FROM EngineEvaluation e WHERE e.match.id = :matchId")
    List<EngineEvaluation> findByMatchId(@Param("matchId") Integer matchId);
}
