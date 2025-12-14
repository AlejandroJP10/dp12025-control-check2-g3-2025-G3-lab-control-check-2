package es.us.dp1.chess.tournament.analysis;

import es.us.dp1.chess.tournament.match.ChessMatch;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EngineEvaluation {
    Integer depth;
    Integer mateIn;
    Integer move;

    @Transient
    ChessMatch  match;

}
