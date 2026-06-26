package macra.TariOraseApeMunti.repository;

import macra.TariOraseApeMunti.domain.Game;
import org.springframework.stereotype.Repository;

@Repository
public class GameRepository extends AbstractRepository<Game, Long>{

    public GameRepository() {
        super(Game.class);
    }
}
