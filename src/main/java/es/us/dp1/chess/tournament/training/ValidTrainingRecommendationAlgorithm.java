package es.us.dp1.chess.tournament.training;

import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.match.ChessMatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class ValidTrainingRecommendationAlgorithm extends TrainingRecommendationAlgorithm {




    @Override
    public Set<TrainingType> recommendTrainingsForUser(Integer userId) {
        List<ChessMatch> partidas = repo.findByPlayerId(userId);
        long partidasGanadas = partidas.stream()
                .filter(partida -> partida.getWinner() != null && partida.getWinner().getId().equals(userId))
                .count();
        long partidasPerdidas = partidas.stream()
                .filter(partida -> partida.getWinner() == null || !partida.getWinner().getId().equals(userId))
                .count();

        long totalPartidas = partidasGanadas + partidasPerdidas;
        if (totalPartidas == 0) {
            return Set.of(TrainingType.BASIC_RULES);
        }

        double porcentajeGanadas = partidasGanadas / (double) totalPartidas;
        if (partidasGanadas >= partidasPerdidas) {
            return Set.of();
        } else if (porcentajeGanadas >= 0.15) {
            return Set.of(TrainingType.OPENING, TrainingType.CLOSING);
        } else {
            return Set.of(TrainingType.BASIC_RULES);
        }
    }

}
