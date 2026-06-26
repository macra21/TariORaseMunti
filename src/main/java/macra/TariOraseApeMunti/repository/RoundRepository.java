package macra.TariOraseApeMunti.repository;

import macra.TariOraseApeMunti.domain.Round;
import org.springframework.stereotype.Repository;

@Repository
public class RoundRepository extends AbstractRepository<Round, Long> {
    public RoundRepository() {
        super(Round.class);
    }
}
