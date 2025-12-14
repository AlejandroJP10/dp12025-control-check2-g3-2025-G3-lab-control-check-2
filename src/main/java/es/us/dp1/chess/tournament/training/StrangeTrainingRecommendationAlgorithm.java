package es.us.dp1.chess.tournament.training;

import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.match.ChessMatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class StrangeTrainingRecommendationAlgorithm extends TrainingRecommendationAlgorithm {




    @Override
    public Set<TrainingType> recommendTrainingsForUser(Integer userId) {
        List<ChessMatch> partidas = repo.findByPlayerId(userId);
        int partidasGanadas = partidas.stream()
                .filter(partida -> partida.getWinner() != null && partida.getWinner().getId().equals(userId))
                .toList().size();
        int partidasPerdidas = partidas.stream()
                .filter(partida -> partida.getWinner() != null && !partida.getWinner().getId().equals(userId))
                .toList().size();
        double porcentajeGanadas = partidasGanadas/(double)(partidasGanadas + partidasPerdidas);
        if (porcentajeGanadas>=50.0) {
            return Set.of(TrainingType.OPENING, TrainingType.CLOSING, TrainingType.BASIC_RULES);
        } else if (porcentajeGanadas>=10.0) {
            return Set.of(TrainingType.OPENING, TrainingType.CLOSING);
        }else
            return Set.of();
    }

}
