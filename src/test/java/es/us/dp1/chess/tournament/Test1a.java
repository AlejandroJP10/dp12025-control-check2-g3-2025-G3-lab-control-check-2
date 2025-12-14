package es.us.dp1.chess.tournament;

import es.us.dp1.chess.tournament.analysis.Commentary;
import es.us.dp1.chess.tournament.analysis.CommentaryRepository;
import es.us.dp1.chess.tournament.analysis.EngineEvaluation;
import es.us.dp1.chess.tournament.analysis.EngineEvaluationRepository;
import es.us.dp1.chess.tournament.match.ChessBoard;
import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.user.Authorities;
import es.us.dp1.chess.tournament.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest()
public class Test1a extends ReflexiveTest{

    @Autowired(required = false)
    CommentaryRepository CommentaryRepository;

    @Autowired(required = false)
    EngineEvaluationRepository EngineEvaluationRepository;

    @Autowired
    EntityManager em;

    @Test
    public void test1aRepositoriesExist(){
        assertNotNull(EngineEvaluationRepository,"The EngineEvaluation repository was not injected into the tests, its autowired value was null");
        assertNotNull(CommentaryRepository,"The Commentary repository was not injected into the tests, its autowired value was null");

        test1aEngineEvaluationRepositoriesContainsMethod();
        test1aCommentaryRepositoryContainsMethod();
    }

    public void test1aEngineEvaluationRepositoriesContainsMethod(){
        if(EngineEvaluationRepository!=null){
            Object v=EngineEvaluationRepository.findById(12);
            assertFalse(null!=v && ((Optional)v).isPresent(), "No result (null) should be returned for a EngineEvaluation that does not exist");
        }else
            fail("The EngineEvaluation repository was not injected into the tests, its autowired value was null");
    }

    public void test1aCommentaryRepositoryContainsMethod(){
        if(CommentaryRepository!=null){
            Object v=CommentaryRepository.findById(12);
            assertFalse(null!=v && ((Optional)v).isPresent(), "No result (null) should be returned for a Commentary that does not exist");
        }else
            fail("The Commentary repository was not injected into the tests, its autowired value was null");
    }




    @Test
    public void test1CheckCommentaryConstraints() {
         Map<String,List<Object>> invalidValues=Map.of(
                                            "title",     List.of(
                                                    "      ",
                                                    "a",
                                                    "En un lugar de la Mancha, de cuyo nombre no quiero acordarme, no ha mucho tiempo que vivía un hidalgo de los de lanza en astillero, adarga antigua, rocín flaco y galgo corredor. Una olla de algo más vaca que carnero, salpicón las más noches, duelos y quebrantos los sábados, lentejas los viernes, algún palomino de añadidura los domingos, consumían las tres partes de su hacienda. "),
                                            "content", List.of("      ",
                                                    "a",
                                                    "    "
                                                    )
                                            );

        Commentary s=createValidCommentary(em);
        em.persist(s);

        checkThatFieldsAreMandatory(s, em, "title","content","createdAt");

        checkThatValuesAreNotValid(s, invalidValues,em);
    }


    @Test
    public void test1CheckEngineEvaluationContraints() {
         Map<String,List<Object>> invalidValues=Map.of(
                                            "depth", List.of(-1,1000),
                                            "mateIn", List.of(-1,-10),
                                            "move", List.of(-1)
                                            );

        EngineEvaluation t=createValidEngineEvaluation(em);
        em.persist(t);

        checkThatFieldsAreMandatory(t, em, "depth","move");

        checkThatValuesAreNotValid(t, invalidValues,em);
    }

    @Test
    public void test1CheckCommentaryAnnotations() throws NoSuchFieldException, SecurityException {
        assertTrue(classIsAnnotatedWith(Commentary.class,Entity.class));
    }
    @Test
    public void test1CheckEngineEvaluationAnnotations() throws NoSuchFieldException, SecurityException {
        assertTrue(classIsAnnotatedWith(EngineEvaluation.class,Entity.class));
    }


    public static EngineEvaluation createValidEngineEvaluation(EntityManager em){
        EngineEvaluation engineEvaluation = new EngineEvaluation();
        ChessMatch m=null;
        if(em!=null){
            m=em.find(ChessMatch.class, 15);
        }else{
            m=createMatch();
        }
        engineEvaluation.setMatch(m);
        engineEvaluation.setDepth(10);
        engineEvaluation.setMateIn(5);
        engineEvaluation.setMove(20);

        return engineEvaluation;
    }


    public static ChessMatch createMatch() {
        ChessMatch match=new ChessMatch();
        match.setName("Test Match");
        match.setStart( LocalDateTime.of(2025, 11, 1, 12, 0));
        match.setFinish( LocalDateTime.of(2025, 11, 1, 13, 0));
        match.setTurnDuration(60L);
        match.setWhitePlayer(createUser("José Maestre"));
        match.setBlackPlayer(createUser("Gary Kasparov"));
        match.setWinner(null);
        match.setBoard(new ChessBoard());
        return match;
    }

    public static Commentary createValidCommentary(EntityManager em){
        Commentary commentary=new Commentary();
        ChessMatch m=null;
        if(em!=null){
            m=em.find(ChessMatch.class, 15);
        }else{
            m=createMatch();
        }
        commentary.setMatch(m);
        commentary.setTitle("Great match!");
        commentary.setContent("I really enjoyed watching this match between two great players.");
        commentary.setCreatedAt(LocalDateTime.of(2025, 11, 2, 15, 30));
        commentary.setPlayer(m.getWhitePlayer());
        return commentary;
    }


    public static User createUser(String name){
        Authorities a1=new Authorities();
        a1.setAuthority("PANA");
        User u1=new User();
        setValue(u1,"username",String.class,name);
        setValue(u1, "authority", Authorities.class, a1);
        return u1;
    }

}
