package macra.TariOraseApeMunti.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "Rounds")
public class Round extends Identifiable {
    @ManyToOne
    @JoinColumn(name = "game_id")
    private Game game;

    private Integer number; // number of the round in the current game

    private String letter; // the letter chosen that round
}
