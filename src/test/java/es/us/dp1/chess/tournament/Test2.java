package es.us.dp1.chess.tournament;

import es.us.dp1.chess.tournament.analysis.Commentary;
import es.us.dp1.chess.tournament.analysis.EngineEvaluation;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest()
public class Test2 extends ReflexiveTest {

    @Autowired
    EntityManager em;


    // ---------- Commentaries: valores básicos ----------

    @Test
    public void test2aInitialCommentary1() {
        Commentary c1 = em.find(Commentary.class, 1);
        assertNotNull(c1, "There should exist a Commentary with id:1");

        assertEquals("What a fault of White!", c1.getTitle());
        assertEquals("In the middlegame, White missed a critical tactical sequence.",
                c1.getContent());
        assertEquals(LocalDateTime.of(2024, 1, 10, 15, 23),
                c1.getCreatedAt());
    }

    @Test
    public void test2aInitialCommentary2() {
        Commentary c2 = em.find(Commentary.class, 2);
        assertNotNull(c2, "There should exist a Commentary with id:2");

        assertEquals("A promising set of final moves", c2.getTitle());
        assertEquals("The endgame technique needs refinement, especially king activity.",
                c2.getContent());
        assertEquals(LocalDateTime.of(2024, 1, 11, 12, 1),
                c2.getCreatedAt());
    }

    // ---------- Commentaries: relaciones con Match y Player ----------

    @Test
    public void test2bCommentaryLinksToMatchAndPlayer() {
        String matchGetter = "getMatch";
        String playerGetter = "getPlayer";

        // Ambos comentarios asociados a la partida con id = 105
        checkLinkedById(Commentary.class, 1, matchGetter, 5, em);
        checkLinkedById(Commentary.class, 2, matchGetter, 5, em);

        // Dirigidos al usuario (player) con id = 4 y 5 respectivamente
        checkLinkedById(Commentary.class, 1, playerGetter, 4, em);
        checkLinkedById(Commentary.class, 2, playerGetter, 5, em);
    }

    // ---------- EngineEvaluations: valores básicos ----------

    @Test
    public void test2cInitialEngineEval1() {
        EngineEvaluation e1 = em.find(EngineEvaluation.class, 1);
        assertNotNull(e1, "There should exist an EngineEvaluation with id:1");

        assertEquals(28, e1.getDepth());
        assertNull(e1.getMateIn(), "EngineEval 1 should have mateIn = null");
        assertEquals(14, e1.getMove());
    }

    @Test
    public void test2cInitialEngineEval2() {
        EngineEvaluation e2 = em.find(EngineEvaluation.class, 2);
        assertNotNull(e2, "There should exist an EngineEvaluation with id:2");

        assertEquals(32, e2.getDepth());
        assertEquals(4, e2.getMateIn());
        assertEquals(23, e2.getMove());
    }

    // ---------- EngineEvaluations: relación con Match ----------

    @Test
    public void test2EngineEvalLinksToMatch() {
        String matchGetter = "getMatch";

        // Ambas evaluaciones asociadas a la partida con id = 5
        checkLinkedById(EngineEvaluation.class, 1, matchGetter, 5, em);
        checkLinkedById(EngineEvaluation.class, 2, matchGetter, 5, em);
    }


}
