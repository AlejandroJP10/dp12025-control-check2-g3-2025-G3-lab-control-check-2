package es.us.dp1.chess.tournament.training;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TrainingRecommendationAlgorithmTest {

/*  SUMMARY OF PLAYERS AND THEIR MATCHES (ACCORDING TO THE INITIAL DATASET):
 =========================================================================================
 ID  | Username | Matches Played    | Matches Won       | Matches Lost      | Win Ratio %
=========================================================================================
  4  | player1  |        7          |         1         |         6         |   14.29 %
-----------------------------------------------------------------------------------------
  5  | player2  |        7          |         2         |         5         |   28.57 %
-----------------------------------------------------------------------------------------
  6  | player3  |        4          |         3         |         1         |   75.00 %
-----------------------------------------------------------------------------------------
 7–13| player4–player10 
     |        0          |         0         |         0         |    0.00 %  (no han jugado)
========================================================================================= 
 * 
 * 
 */

    // This is your SUT:
    TrainingRecommendationAlgorithm algorithm=null;

    // Gana menos del 15% (1 de 7 -> 14.29%) => solo BASIC_RULES
    @Test
    public void playerWinningLessThan15PercentGetsBasicRules(){
        // Arrange
        Integer player1Id = 4;
        // Act
        Set<TrainingType> result = algorithm.recommendTrainingsForUser(player1Id);
        // Assert
        assertNotNull(result);
        assertEquals(Set.of(TrainingType.BASIC_RULES), result);
    }

    // Gana entre el 15% y el 49.9% (2 de 7 -> 28.57%) => OPENING y CLOSING
    @Test
    public void playerWinningBetween15And50PercentGetsOpeningAndClosing(){
        // Arrange
        Integer player2Id = 5;
        // Act
        Set<TrainingType> result = algorithm.recommendTrainingsForUser(player2Id);
        // Assert
        assertNotNull(result);
        assertEquals(Set.of(TrainingType.OPENING, TrainingType.CLOSING), result);
    }

    // Gana igual o más de las que pierde (3 de 4 -> 75%) => ninguna recomendación
    @Test
    public void playerWinningAtLeastAsManyAsLostGetsNoRecommendation(){
        // Arrange
        Integer player3Id = 6;
        // Act
        Set<TrainingType> result = algorithm.recommendTrainingsForUser(player3Id);
        // Assert
        assertNotNull(result);
        assertEquals(Set.of(), result);
    }

    // No ha jugado ninguna partida => solo BASIC_RULES
    @Test
    public void playerWithoutMatchesGetsBasicRules(){
        // Arrange
        Integer player4Id = 7;
        // Act
        Set<TrainingType> result = algorithm.recommendTrainingsForUser(player4Id);
        // Assert
        assertNotNull(result);
        assertEquals(Set.of(TrainingType.BASIC_RULES), result);
    }

    public void setAlgorithm(TrainingRecommendationAlgorithm value){
        this.algorithm=value;
    }
}
