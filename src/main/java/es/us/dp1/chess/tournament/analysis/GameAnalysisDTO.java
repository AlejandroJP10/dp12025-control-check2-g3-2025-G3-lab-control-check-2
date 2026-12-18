package es.us.dp1.chess.tournament.analysis;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO con el formato JSON que devuelve GET /api/v1/games/{gameId}/analysis
 */
public record GameAnalysisDTO(
        Integer gameId,
        String event,
        List<String> players,
        List<CommentaryDTO> commentaries,
        List<EvaluationDTO> evaluations) {

    public record CommentaryDTO(String title, String text, String toPlayer, LocalDateTime createdAt) {
    }

    public record EvaluationDTO(Integer depth, Integer mateIn, Integer move) {
    }
}
