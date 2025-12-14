package es.us.dp1.chess.tournament.training;

import java.util.Set;

public class CrappyTrainingRecommendationAlgorithm extends TrainingRecommendationAlgorithm {

    @Override
    public Set<TrainingType> recommendTrainingsForUser(Integer userId) {
        // Crappy implementation that always returns all the training types
        return Set.of(TrainingType.OPENING, TrainingType.CLOSING, TrainingType.BASIC_RULES);
    }
}
