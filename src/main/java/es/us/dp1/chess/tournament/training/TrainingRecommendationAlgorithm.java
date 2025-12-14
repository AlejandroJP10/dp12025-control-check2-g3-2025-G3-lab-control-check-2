package es.us.dp1.chess.tournament.training;

import es.us.dp1.chess.tournament.match.ChessMatchRepository;

import java.util.Set;

public abstract class TrainingRecommendationAlgorithm {
    ChessMatchRepository repo;

    public abstract Set<TrainingType> recommendTrainingsForUser(Integer userId);

    public void setRepo(ChessMatchRepository rep){
        this.repo=rep;
    }
}
