package macra.TariOraseApeMunti.service;

import lombok.Getter;
import macra.TariOraseApeMunti.domain.*;
import macra.TariOraseApeMunti.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utils.Observer.Observable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
@Getter
public class GameLogicService extends Observable {
    @Autowired
    private AnswerRepository answerRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private GameRepository gameRepository;
    @Autowired
    private PlayerRepository playerRepository;
    @Autowired
    private PlayerAnswerRepository playerAnswerRepository;
    @Autowired
    private RoundRepository roundRepository;

    private final Integer MAX_PLAYERS = 3;

    // idle - nothing happening
    // waiting - one player and less than MAX_PLAYERS joined
    // playing - the game is running(MAX_PLAYERS players in the lobby) -> at the end it goes back to idle
    private String gameState = "idle";

    private final List<Player> lobby = new ArrayList<>();
    private final ConcurrentMap<Player, Integer> playerPoints = new ConcurrentHashMap<>();

    private final List<Category> categories = new ArrayList<>();

    private Integer numOfPlayerAnswers;

    private Game game;

    private Round currentRound;

    public synchronized boolean joinLobby(String username, Integer age){
        Player player = playerRepository.findByUsername(username);
        if (player == null){
            return false;
        }
        //prevent multiple joining of the same user
        if (lobby.stream().anyMatch(p -> p.getUsername().equalsIgnoreCase(username))) {
            return true;
        }

        // first player
        // idle => waiting
        if (lobby.isEmpty() && Objects.equals(gameState, "idle")){
            resetLobby();
            gameState = "waiting";
        }

        // still room to join the lobby
        if(lobby.size() < MAX_PLAYERS){
            lobby.add(player);
            playerPoints.put(player, 0);
            //lobby full => game starting
            if (lobby.size() == MAX_PLAYERS){
                gameState = "playing";

                //sort players by age
                lobby.sort(Comparator.comparing(Player::getAge));
                categories.addAll(categoryRepository.findRandomN(MAX_PLAYERS+1));

                notifyObservers("playing"); // let the player know the game has started
            }
        } else {
            return false;
        }
        return true;
    }

    public synchronized void makeAMove(String username, Map<String, String> categoryAnswers){ // make this shiiiii thread safe 🧵🦺 loooooooong speeed
        if (lobby.stream().noneMatch(p -> p.getUsername().equals(username))) {
            return;
        }

        Player player = lobby.stream()
                .filter(p -> p.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);

        for (Map.Entry<String, String> entry : categoryAnswers.entrySet()) {
            String categoryName = entry.getKey();
            String answer = entry.getValue();

            Category category = categoryRepository.findByName(categoryName);
            List<Answer> trueAnswers = answerRepository.findByCategoryId(category.getId());

            Integer obtainedPoints = 0;

            if (currentRound.getLetter() != null && answer.toLowerCase().startsWith(currentRound.getLetter().toLowerCase())) {
                Optional<Answer> matchedAnswerOpt = trueAnswers.stream()
                        .filter(x -> x.getAnswer().equalsIgnoreCase(answer))
                        .sorted(Comparator.comparing(Answer::getPoints).reversed())    // if there are multiple equal answers we get the one with most points
                        .findFirst();

                if (matchedAnswerOpt.isPresent()) {
                    obtainedPoints =  matchedAnswerOpt.get().getPoints();
                }
            }

            playerPoints.put(player, playerPoints.get(player) + obtainedPoints);

            PlayerAnswer playerAnswer = new PlayerAnswer();
            playerAnswer.setPlayer(player);
            playerAnswer.setCategory(category);
            playerAnswer.setAnswer(answer);
            playerAnswer.setPointsObtained(obtainedPoints);
            playerAnswer.setRound(currentRound);
            playerAnswerRepository.save(playerAnswer);
        }

        if (numOfPlayerAnswers + 1 == MAX_PLAYERS){
            numOfPlayerAnswers = 0;

            roundRepository.update(currentRound);
            int nextRoundNum = currentRound.getNumber() + 1;

            if (nextRoundNum > MAX_PLAYERS) { // game ended
                notifyObservers("endGame");
                lobby.clear();
                playerPoints.clear();
                gameState = "idle";
                notifyObservers("playing");
            } else { // next rounds
                currentRound = new Round();
                currentRound.setGame(game);
                currentRound.setNumber(nextRoundNum);
                roundRepository.save(currentRound);
                notifyObservers("playing");
            }
        } else{
            numOfPlayerAnswers++;
            notifyObservers("playing");
        }
    }

    public String generateLetter(String username) {
        Player player = playerRepository.findByUsername(username);
        if (player == null || !lobby.get(currentRound.getNumber()-1).getUsername().equals(username) ){
            return null;
        }

        Random random = new Random();
        int offset = random.nextInt(26);

        char randomChar = (char) ('a' + offset);

        String letter = String.valueOf(randomChar);

        if (currentRound != null) {
            currentRound.setLetter(letter);
            roundRepository.update(currentRound);
        }
        notifyObservers("playing");//just to get the letter in the GameStateDTO
        return letter;
    }

    private void resetLobby(){
        lobby.clear();
        playerPoints.clear();

        numOfPlayerAnswers = 0;

        game = new Game();
        gameRepository.save(game);

        currentRound = new Round();
        currentRound.setGame(game);
        currentRound.setNumber(1);
        roundRepository.save(currentRound);

        gameState = "idle";
    }
}
