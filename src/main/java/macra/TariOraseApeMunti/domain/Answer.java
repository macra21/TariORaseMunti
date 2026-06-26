package macra.TariOraseApeMunti.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Answers")
public class Answer extends Identifiable{
    @ManyToOne
    @JoinColumn(name = "category_id")
    Category category;

    private String answer;

    private Integer points;
}
