package es.us.dp1.chess.tournament.analysis;

import es.us.dp1.chess.tournament.exceptions.ResourceNotFoundException;
import es.us.dp1.chess.tournament.match.ChessEvent;
import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.user.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/games")
public class GameAnalysisController {

    private final GameAnalysisService gameAnalysisService;

    @Autowired
    public GameAnalysisController(GameAnalysisService gameAnalysisService) {
        this.gameAnalysisService = gameAnalysisService;
    }

    @GetMapping("/{gameId}/analysis")
    public ResponseEntity<GameAnalysisDTO> getGameAnalysis(@PathVariable("gameId") Integer gameId) {
        // Seguridad: sin autenticar -> 401; autenticado pero no ADMIN ni COACH -> 403
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken)
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        boolean allowed = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN") || a.getAuthority().equals("COACH"));
        if (!allowed)
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);

        // Partida inexistente -> 404
        ChessMatch match = gameAnalysisService.getMatchById(gameId);
        if (match == null)
            throw new ResourceNotFoundException("Match with id " + gameId + " not found");

        ChessEvent event = gameAnalysisService.getEventByMatchId(gameId);
        String eventName = event != null ? event.getName() : null;

        List<String> players = List.of(username(match.getWhitePlayer()), username(match.getBlackPlayer()));

        List<GameAnalysisDTO.CommentaryDTO> commentaries = gameAnalysisService.getCommentariesForMatch(gameId).stream()
                .map(c -> new GameAnalysisDTO.CommentaryDTO(c.getTitle(), c.getContent(), username(c.getPlayer()), c.getCreatedAt()))
                .toList();

        List<GameAnalysisDTO.EvaluationDTO> evaluations = gameAnalysisService.getEngineEvaluationsForMatch(gameId).stream()
                .map(e -> new GameAnalysisDTO.EvaluationDTO(e.getDepth(), e.getMateIn(), e.getMove()))
                .toList();

        return new ResponseEntity<>(new GameAnalysisDTO(match.getId(), eventName, players, commentaries, evaluations),
                HttpStatus.OK);
    }

    private String username(User user) {
        return user != null ? user.getUsername() : "";
    }

}
