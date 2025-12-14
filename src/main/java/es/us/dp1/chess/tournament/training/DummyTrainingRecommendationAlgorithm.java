package es.us.dp1.chess.tournament.training;

import java.util.Set;

public class DummyTrainingRecommendationAlgorithm extends TrainingRecommendationAlgorithm {

    @Override
    public Set<TrainingType> recommendTrainingsForUser(Integer userId) {
        // Dummy implementation that returns an empty set
        return java.util.Collections.emptySet();
    }

}
