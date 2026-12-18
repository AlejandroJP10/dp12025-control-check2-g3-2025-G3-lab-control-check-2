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

    @Query("SELECT u FROM ChessMatch m, User u "
            + "WHERE (m.whitePlayer = u OR m.blackPlayer = u) "
            + "AND m.finish IS NOT NULL "
            + "AND m.winner IS NOT NULL AND m.winner <> u "
            + "AND m.start >= :from "
            + "AND m IN (SELECT em FROM Federation f JOIN f.organizedEvents e JOIN e.matches em "
            + "          WHERE f IN :federations) "
            + "GROUP BY u "
            + "HAVING COUNT(m) >= :numberOfMatchesLost "
            + "ORDER BY COUNT(m) DESC")
    Set<User> findPlayersLosingMatches(
            @Param("federations") Set<Federation> federations,
            @Param("from") LocalDateTime from,
            @Param("numberOfMatchesLost") int numberOfMatchesLost
        );
}
