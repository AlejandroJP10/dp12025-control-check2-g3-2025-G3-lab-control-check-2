package es.us.dp1.chess.tournament;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.chess.tournament.analysis.GameAnalysisRepository;
import es.us.dp1.chess.tournament.match.Federation;
import es.us.dp1.chess.tournament.user.User;
import jakarta.persistence.EntityManager;

@DataJpaTest
public class Test4 extends ReflexiveTest {

    @Autowired(required = false)
    private GameAnalysisRepository gameRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void test4PlayersBelowRatioReturned() {    
        assertNotNull(gameRepository, "GameRepository should be available for querying players with low win ratio");

        Federation fed1 = entityManager.find(Federation.class, 1);
        Federation fed2 = entityManager.find(Federation.class, 2);
        assertNotNull(fed1, "Federation 1 should exist in initial data");
        assertNotNull(fed2, "Federation 2 should exist in initial data");

        // 1) Solo federación 1, desde 2025-02-01, ratio 0.3 -> solo el jugador 5 (ratio 0.0)
        Set<User> onlyFed1Below03 = gameRepository.findPlayersWithWinRatioBelow(
            Set.of(fed1),
            LocalDateTime.of(2025, 2, 1, 0, 0, 0),
            0.3
        );

        assertEquals(1, onlyFed1Below03.size(),
            "With federation 1 and ratio 0.3, only player 5 should be below the threshold");
        Integer onlyFed1Below03Id = onlyFed1Below03.iterator().next().getId();
        assertEquals(5, onlyFed1Below03Id,
            "Player 5 should be the only player below 0.3 in federation 1 from 2025-02-01");

        // 2) Solo federación 1, desde 2025-02-01, ratio 0.4 -> jugadores 4 (~0.33) y 5 (0.0)
        Set<User> onlyFed1Below04 = gameRepository.findPlayersWithWinRatioBelow(
            Set.of(fed1),
            LocalDateTime.of(2025, 2, 1, 0, 0, 0),
            0.4
        );

        Set<Integer> onlyFed1Below04Ids = onlyFed1Below04.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(2, onlyFed1Below04Ids.size(),
            "With federation 1 and ratio 0.4, players 4 and 5 should be below the threshold");
        assertTrue(onlyFed1Below04Ids.containsAll(Set.of(4, 5)),
            "Players with ids 4 and 5 should be flagged when ratio is 0.4 for federation 1");

        // 3) Federaciones 1 y 2, desde 2025-02-01, ratio 0.3 -> solo el jugador 4 (0.25).
        Set<User> bothFederationsBelow03 = gameRepository.findPlayersWithWinRatioBelow(
            Set.of(fed1, fed2),
            LocalDateTime.of(2025, 2, 1, 0, 0, 0),
            0.3
        );

        Set<Integer> bothFederationsBelow03Ids = bothFederationsBelow03.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(1, bothFederationsBelow03Ids.size(),
            "With federations 1 and 2 and ratio 0.3, only player 4 should be below the threshold");
        assertTrue(bothFederationsBelow03Ids.contains(4),
            "Player with id 4 should be flagged when considering federations 1 and 2 from 2025-02-01 and ratio 0.3");

        // 4) Federaciones 1 y 2, desde 2020-02-01 (incluye la partida 304), ratio 0.3 -> también solo jugador 4.
        Set<User> bothFederationsFrom2020Below03 = gameRepository.findPlayersWithWinRatioBelow(
            Set.of(fed1, fed2),
            LocalDateTime.of(2020, 2, 1, 0, 0, 0),
            0.3
        );

        Set<Integer> bothFederationsFrom2020Below03Ids = bothFederationsFrom2020Below03.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(1, bothFederationsFrom2020Below03Ids.size(),
            "With federations 1 and 2 from 2020-02-01 and ratio 0.3, only player 4 should be below the threshold");
        assertTrue(bothFederationsFrom2020Below03Ids.contains(4),
            "Player with id 4 should remain the only one below 0.3 when including earlier matches");
    }
}