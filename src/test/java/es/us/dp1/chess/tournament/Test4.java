package es.us.dp1.chess.tournament;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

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
    void test4FindPlayersLosingMatches_expectedPlayersReturnedWithUpdatedSeed() {
        assertNotNull(gameRepository,
            "GameAnalysisRepository should be available for querying players losing matches");

        Federation fed1 = entityManager.find(Federation.class, 1);
        Federation fed2 = entityManager.find(Federation.class, 2);
        assertNotNull(fed1, "Federation 1 should exist in initial data");
        assertNotNull(fed2, "Federation 2 should exist in initial data");

        /*         
         *
         * Therefore:
         *   - Fed1, from 2025-02-01: losses -> player4=2 (302,306), player5=1 (303)
         *   - Fed2, from 2025-02-01: losses -> player4=1 (305)
         *   - Fed1+Fed2, from 2025-02-01: losses -> player4=3 (302,306,305), player5=1 (303)
         *   - Fed1+Fed2, from 2020-02-01: losses -> player4=3, player5=1, player6=1 (304)
         */

        // 1) Solo federación 1, desde 2025-02-01, >= 1 derrota -> {4,5}
        Set<User> fed1From2025Min1 = gameRepository.findPlayersLosingMatches(
            Set.of(fed1),
            LocalDateTime.of(2025, 2, 1,0,0,0),
            1
        );

        Set<Integer> fed1From2025Min1Ids = fed1From2025Min1.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(Set.of(4, 5), fed1From2025Min1Ids,
            "Fed1 from 2025-02-01 with >=1 loss should return players 4 and 5");

        // 2) Solo federación 1, desde 2025-02-01, >= 2 derrotas -> {4}
        Set<User> fed1From2025Min2 = gameRepository.findPlayersLosingMatches(
            Set.of(fed1),
            LocalDateTime.of(2025, 2, 1,0,0,0),
            2
        );

        Set<Integer> fed1From2025Min2Ids = fed1From2025Min2.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(Set.of(4), fed1From2025Min2Ids,
            "Fed1 from 2025-02-01 with >=2 losses should return only player 4");

        // 3) Solo federación 2, desde 2025-02-01, >= 1 derrota -> {4}
        Set<User> fed2From2025Min1 = gameRepository.findPlayersLosingMatches(
            Set.of(fed2),
            LocalDateTime.of(2025, 2, 1,0,0,0),
            1
        );

        Set<Integer> fed2From2025Min1Ids = fed2From2025Min1.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(Set.of(4), fed2From2025Min1Ids,
            "Fed2 from 2025-02-01 with >=1 loss should return only player 4");

        // 4) Federaciones 1 y 2, desde 2025-02-01, >= 2 derrotas -> {4} (porque 4 tiene 3)
        Set<User> bothFrom2025Min2 = gameRepository.findPlayersLosingMatches(
            Set.of(fed1, fed2),
            LocalDateTime.of(2025, 2, 1,0,0,0),
            2
        );

        Set<Integer> bothFrom2025Min2Ids = bothFrom2025Min2.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(Set.of(4), bothFrom2025Min2Ids,
            "Fed1+Fed2 from 2025-02-01 with >=2 losses should return only player 4");

        // 5) Federaciones 1 y 2, desde 2020-02-01 (incluye match 304), >= 1 derrota -> {4,5,6}
        Set<User> bothFrom2020Min1 = gameRepository.findPlayersLosingMatches(
            Set.of(fed1, fed2),
            LocalDateTime.of(2020, 2, 1,0,0,0),
            1
        );

        Set<Integer> bothFrom2020Min1Ids = bothFrom2020Min1.stream()
            .map(User::getId)
            .collect(Collectors.toSet());

        assertEquals(Set.of(4, 5, 6), bothFrom2020Min1Ids,
            "Fed1+Fed2 from 2020-02-01 with >=1 loss should return players 4, 5 and 6");

        // 6) Control negativo: federación 1 desde 2025-02-01, >= 3 derrotas -> vacío (4 tiene 2 en fed1)
        Set<User> fed1From2025Min3 = gameRepository.findPlayersLosingMatches(
            Set.of(fed1),
            LocalDateTime.of(2025, 2, 1,0,0,0),
            3
        );

        assertTrue(fed1From2025Min3.isEmpty(),
            "Fed1 from 2025-02-01 with >=3 losses should be empty because player 4 has only 2 losses in fed1");
    }
}
