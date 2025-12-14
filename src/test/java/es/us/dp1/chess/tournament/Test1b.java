package es.us.dp1.chess.tournament;


import es.us.dp1.chess.tournament.analysis.Commentary;
import es.us.dp1.chess.tournament.analysis.EngineEvaluation;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest()
public class Test1b extends ReflexiveTest{

    @Test
    public void test1bCommentaryMatchAnnotation() {
        checkThatFieldIsAnnotatedWith(Commentary.class, "match", ManyToOne.class);
        checkThatFieldIsAnnotatedWith(Commentary.class, "match", NotNull.class);
    }

    @Test
    public void test1bCommentaryPlayerAnnotation() {
        checkThatFieldIsAnnotatedWith(Commentary.class, "player", ManyToOne.class);
        checkThatFieldIsAnnotatedWith(Commentary.class, "player", NotNull.class);
    }

    @Test
    public void test2EngineEvaluationMatchAnnotation() {
        checkThatFieldIsAnnotatedWith(EngineEvaluation.class, "match", ManyToOne.class);
        checkThatFieldIsAnnotatedWith(EngineEvaluation.class, "match", NotNull.class);
    }

}
