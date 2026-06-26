package macra.TariOraseApeMunti.controller;

import jakarta.annotation.PostConstruct;
import macra.TariOraseApeMunti.domain.*;
import macra.TariOraseApeMunti.repository.PlayerAnswerRepository;
import macra.TariOraseApeMunti.service.GameLogicService;
import utils.Observer.Observer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*")
@RestController
public class MockController implements Observer {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private GameLogicService gameLogicService;

    @Autowired
    private PlayerAnswerRepository playerAnswerRepository;

    @PostConstruct
    public void init() {
        gameLogicService.addObserver(this);
    }



    @Override
    public void doUpdate(String message) {
        if(message.equals("playing")) {
            GameStateDTO state = getCurrentState();
            messagingTemplate.convertAndSend("/topic/game", state);
        } else if (message.equals("endGame")) {
            EndGameDTO stats = getEndStats();
            messagingTemplate.convertAndSend("/topic/game-end", stats);
        }
    }

    @PostMapping("/api/game/state")
    @ResponseBody
    public ResponseEntity<?> getGameState(){
        return ResponseEntity.ok(getCurrentState());
    }

    @PostMapping("/api/game/join")
    @ResponseBody
    public ResponseEntity<?> join(@RequestBody JoinRequest request){
        boolean ok = gameLogicService.joinLobby(request.username(), request.age());
        if (ok){
            return ResponseEntity.ok(getCurrentState());
        } else {
            return ResponseEntity.badRequest().body("Failed to join lobby");
        }
    }

    @PostMapping("/api/game/move")
    @ResponseBody
    public ResponseEntity<?> move(@RequestBody MoveRequest request){
        gameLogicService.makeAMove(request.username(), request.answers());
        return ResponseEntity.ok("Answer received bober🦫");
    }

    @PostMapping("/api/game/letter/{username}")
    @ResponseBody
    public ResponseEntity<?> letter(@PathVariable String username){
        String letter = gameLogicService.generateLetter(username);
        if (letter == null){
            return ResponseEntity.badRequest().body("Not your turn to generate a letter!");
        } else {
            return ResponseEntity.ok(letter);
        }
    }

    @PostMapping("/api/game/games")
    @ResponseBody
    public ResponseEntity<?> getGames(){
        return ResponseEntity.ok(gameLogicService.getGameRepository().findAll());
    }

    @PostMapping("/api/game/categories")
    @ResponseBody
    public ResponseEntity<?> getCategories(){
        return ResponseEntity.ok(gameLogicService.getCategoryRepository().findAll());
    }

    @PostMapping("/api/game/rest1")
    @ResponseBody
    public ResponseEntity<?> getRest1(@RequestParam Long gameId){
        return ResponseEntity.ok(gameLogicService.getPlayerRepository().findByGameAndMinRoundsWon(gameId, gameLogicService.getMAX_PLAYERS()));
    }

    @PostMapping("/api/game/answer")
    public ResponseEntity<?> getRest2(@RequestParam Long categoryId, @RequestParam String answer, @RequestParam Integer points){
        Category category = gameLogicService.getCategoryRepository().findById(categoryId);
        if (category == null) {
            return ResponseEntity.badRequest().body("Category does not exist!");
        }
        gameLogicService.getAnswerRepository().save(new Answer(category, answer, points));
        return ResponseEntity.ok("The answer was saved");
    }

    private GameStateDTO getCurrentState(){
        Map<String, Integer> playerPoints = new HashMap<>();
        gameLogicService.getPlayerPoints().forEach((k, v) -> playerPoints.put(k.getUsername(), v));

        return new GameStateDTO(
                gameLogicService.getGameState(),
                gameLogicService.getMAX_PLAYERS(),
                gameLogicService.getLobby(),
                playerPoints,
                gameLogicService.getCategories(),
                gameLogicService.getNumOfPlayerAnswers(),
                gameLogicService.getGame(),
                gameLogicService.getCurrentRound()
        );
    }

    // AI generated, nu mai am chef
    public EndGameDTO getEndStats() {
        Game game = gameLogicService.getGame();
        if (game == null) return new EndGameDTO(List.of(), 0, Map.of());

        List<PlayerAnswer> answers = playerAnswerRepository.findByGameId(game.getId());
        Map<String, List<Integer>> wonRounds = new HashMap<>();

        answers.stream().collect(Collectors.groupingBy(pa -> pa.getRound().getNumber()))
                .forEach((roundNum, roundAnswers) -> {
                    Map<String, Integer> roundScores = new HashMap<>();
                    roundAnswers.forEach(pa -> roundScores.merge(pa.getPlayer().getUsername(), pa.getPointsObtained(), Integer::sum));

                    int maxPoints = roundScores.values().stream().mapToInt(v -> v).max().orElse(0);
                    if (maxPoints > 0) {
                        roundScores.forEach((user, score) -> {
                            if (score == maxPoints) {
                                wonRounds.computeIfAbsent(user, k -> new ArrayList<>()).add(roundNum);
                            }
                        });
                    }
                });

        Map<Player, Integer> totalPoints = gameLogicService.getPlayerPoints();
        int maxTotal = totalPoints.values().stream().mapToInt(v -> v).max().orElse(0);

        List<String> winners = totalPoints.entrySet().stream()
                .filter(e -> e.getValue() == maxTotal && maxTotal > 0)
                .map(e -> e.getKey().getUsername())
                .toList();

        return new EndGameDTO(winners, maxTotal, wonRounds);
    }

    public record GameStateDTO(
            String gameState,
            Integer maxPlayers,
            List<Player> lobby,
            Map<String, Integer> playerPoints,
            List<Category> categories,
            Integer numOfPlayerAnswers,
            Game game,
            Round round
    ){}

    public record JoinRequest(String username, Integer age){}
    // category: answer
    public record MoveRequest(String username, Map<String, String> answers){}

    public record EndGameDTO(
            List<String> winners,
            Integer maxScore,
            Map<String, List<Integer>> playerWonRounds
    ){}
}
