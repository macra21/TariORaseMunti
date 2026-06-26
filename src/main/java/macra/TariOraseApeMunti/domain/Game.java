package macra.TariOraseApeMunti.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Games")
public class Game extends Identifiable{
    //nothing
}
