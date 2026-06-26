package macra.TariOraseApeMunti.repository;

import lombok.extern.log4j.Log4j2;
import macra.TariOraseApeMunti.domain.Player;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Example of repository with all CRUD operations and a custom query.
 * Using SLF4J from lombok(crud operations are also logged).
 */

@Repository
@Log4j2
public class PlayerRepository extends AbstractRepository<Player, Long> {

    public PlayerRepository() {
        super(Player.class);
    }

    public Player findByUsername(String username) {
        log.info("Finding Player by username: {}", username);
        try (Session session = sessionFactory.openSession()) {
            Player player = session.createNativeQuery("SELECT * FROM Players WHERE username = :username", Player.class)
                    .setParameter("username", username)
                    .uniqueResult();
            if (player != null) {
                log.info("Player with username {} found successfully", username);
            } else {
                log.warn("Player with username {} not found", username);
            }
            return player;
        } catch (Exception e) {
            log.error("Error finding player by username {}: {}", username, e.getMessage(), e);
            throw e;
        }
    }

    public List<Player> findByGameAndMinRoundsWon(Long gameId, Integer minRoundsWon) {
        log.info("Finding Players by Game Id {} and minimum {} rounds won in that game", gameId, minRoundsWon);
        try (Session session = sessionFactory.openSession()) {
            // fucking insane query
            List<Player> players = session.createNativeQuery(
                    "SELECT P.* FROM Players P " +
                            "JOIN (" +
                            "    SELECT PA.player_id, PA.round_id " +
                            "    FROM PlayerAnswers PA " +
                            "    JOIN Rounds R ON R.id = PA.round_id " +
                            "    WHERE R.game_id = :gameId " +
                            "    GROUP BY PA.player_id, PA.round_id " +
                            "    HAVING SUM(PA.pointsObtained) >= ALL (" +
                            "        SELECT SUM(PA2.pointsObtained) " +
                            "        FROM PlayerAnswers PA2 " +
                            "        WHERE PA2.round_id = PA.round_id " +
                            "        GROUP BY PA2.player_id" +
                            "    )" +
                            ") AS Winners ON P.id = Winners.player_id " +
                            "GROUP BY P.id, P.username, P.age " +
                            "HAVING COUNT(Winners.round_id) >= :minRoundsWon", Player.class)
                    .setParameter("gameId", gameId)
                    .setParameter("minRoundsWon", minRoundsWon)
                    .list();
            log.info("Found {} players for game {} with min {} rounds won", players.size(), gameId, minRoundsWon);
            return players;
        } catch (Exception e) {
            log.error("Error finding players by game {} and min rounds won {}: {}", gameId, minRoundsWon, e.getMessage(), e);
            throw e;
        }
    }


}
