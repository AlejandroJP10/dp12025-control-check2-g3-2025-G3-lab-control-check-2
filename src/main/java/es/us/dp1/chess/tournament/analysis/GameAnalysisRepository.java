package es.us.dp1.chess.tournament.analysis;

import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.match.Federation;
import es.us.dp1.chess.tournament.user.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Set;

public interface GameAnalysisRepository extends CrudRepository<ChessMatch, Integer> {

    @Query("select u from User u")
    Set<User> findPlayersLosingMatches(
            @Param("federations") Set<Federation> federations,
            @Param("from") LocalDateTime from,
            @Param("numberOfMatchesLost") int numberOfMatchesLost
        );
}
