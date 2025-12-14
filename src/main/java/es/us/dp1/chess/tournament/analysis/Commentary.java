package es.us.dp1.chess.tournament.analysis;


import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.user.User;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Commentary {
    String title;
    String content;
    LocalDateTime createdAt;

    @Transient
    ChessMatch match;
    @Transient
    User player;
}
