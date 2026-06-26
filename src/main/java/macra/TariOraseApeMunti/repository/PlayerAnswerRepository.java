package macra.TariOraseApeMunti.repository;

import macra.TariOraseApeMunti.domain.PlayerAnswer;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PlayerAnswerRepository extends AbstractRepository<PlayerAnswer, Long>{

    public PlayerAnswerRepository() {
        super(PlayerAnswer.class);
    }

    public List<PlayerAnswer> findByGameId(Long gameId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "select pa from PlayerAnswer pa " +
                            "join fetch pa.round r " +
                            "join fetch pa.player p " +
                            "where r.game.id = :gameId", PlayerAnswer.class)
                    .setParameter("gameId", gameId)
                    .list();
        }
    }
}
