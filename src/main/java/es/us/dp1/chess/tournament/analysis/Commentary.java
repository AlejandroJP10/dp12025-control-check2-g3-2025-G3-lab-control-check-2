package es.us.dp1.chess.tournament.analysis;


import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.model.BaseEntity;
import es.us.dp1.chess.tournament.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Commentary extends BaseEntity {

    @NotBlank
    @Size(min = 3, max = 50)
    String title;

    @NotBlank
    @Size(min = 5)
    String content;

    @NotNull
    LocalDateTime createdAt;

    @NotNull
    @ManyToOne(optional = false)
    ChessMatch match;

    @NotNull
    @ManyToOne(optional = false)
    User player;
}
