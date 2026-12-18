package es.us.dp1.chess.tournament.analysis;

import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class EngineEvaluation extends BaseEntity {

    @NotNull
    @Min(1)
    @Max(60)
    Integer depth;

    @Positive
    Integer mateIn;

    @NotNull
    @Positive
    Integer move;

    @NotNull
    @ManyToOne(optional = false)
    ChessMatch  match;

}
