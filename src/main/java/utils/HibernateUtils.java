package utils;

import macra.TariOraseApeMunti.domain.*;
import macra.TariOraseApeMunti.repository.GameRepository;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.context.annotation.Bean;

import macra.TariOraseApeMunti.domain.Player;

@org.springframework.context.annotation.Configuration
public class HibernateUtils {

    @Bean // injecteaza in SessionFactory in repo-uri cand folosesc @Autowired
    public SessionFactory sessionFactory() {
        return new Configuration() // citeste automat hibernate.properties
                .addAnnotatedClass(Player.class)
                .addAnnotatedClass(Answer.class)
                .addAnnotatedClass(Category.class)
                .addAnnotatedClass(Game.class)
                .addAnnotatedClass(PlayerAnswer.class)
                .addAnnotatedClass(Round.class)
                .buildSessionFactory();
    }
}
