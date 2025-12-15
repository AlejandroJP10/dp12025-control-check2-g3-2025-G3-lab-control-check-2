package es.us.dp1.chess.tournament.analysis;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.Query;

public interface EngineEvaluationRepository  {
    Optional<EngineEvaluation> findById(Integer id);
    @Query("SELECT e FROM EngineEvaluation e")
    List<EngineEvaluation> findByMatchId(Integer matchId);
}
