package es.us.dp1.chess.tournament.analysis;

import es.us.dp1.chess.tournament.exceptions.ResourceNotFoundException;
import es.us.dp1.chess.tournament.match.ChessEvent;
import es.us.dp1.chess.tournament.match.ChessEventRepository;
import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.match.ChessMatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class GameAnalysisService {

    private final ChessMatchRepository matchRepository;
    private final CommentaryRepository commentaryRepository;
    private final EngineEvaluationRepository engineEvaluationRepository;
    private final ChessEventRepository chessEventRepository;

    @Autowired
    public GameAnalysisService(ChessMatchRepository matchRepository, Optional<CommentaryRepository> commentaryRepository,
            Optional<EngineEvaluationRepository> engineEvaluationRepository,ChessEventRepository chessEventRepository) {
        this.matchRepository = matchRepository;
        this.commentaryRepository = commentaryRepository.orElse(null);
        this.engineEvaluationRepository = engineEvaluationRepository.orElse(null);
        this.chessEventRepository = chessEventRepository;
    }


    public ChessMatch getMatchById(Integer matchId) {
        Optional<ChessMatch> matchOpt = matchRepository.findById(matchId);
        if (matchOpt.isEmpty()) {
            throw new ResourceNotFoundException("Match with id " + matchId + " not found");
        }
        return matchOpt.get();
    }
    @Transactional(readOnly = true)
    public List<Commentary> getCommentariesForMatch(Integer id) {
        return commentaryRepository.findByMatchId(id);
    }

    @Transactional(readOnly = true)
    public List<EngineEvaluation> getEngineEvaluationsForMatch(Integer id) {
        return engineEvaluationRepository.findByMatchId(id);
    }

    @Transactional(readOnly = true)
    public ChessEvent getEventByMatchId(Integer matchId) {
        return chessEventRepository.findByMatches_Id(matchId);
    }




}
