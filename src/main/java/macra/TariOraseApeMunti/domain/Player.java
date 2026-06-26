package macra.TariOraseApeMunti.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Example of class
 */

@Getter
@Setter
@NoArgsConstructor // for hibernate
@AllArgsConstructor
@Entity
@Table(name = "Players")
public class Player extends Identifiable {
    @Column(unique = true)
    private String username;
    private Integer age;
}
