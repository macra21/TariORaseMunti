package macra.TariOraseApeMunti.repository;

import lombok.extern.log4j.Log4j2;
import macra.TariOraseApeMunti.domain.Answer;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Log4j2
public class AnswerRepository extends AbstractRepository<Answer, Long>{

    public AnswerRepository() {
        super(Answer.class);
    }

    public List<Answer> findByCategoryId(Long categoryId) {
        log.info("Finding Answers by Category Id: {}", categoryId);
        try (Session session = sessionFactory.openSession()) {
            List<Answer> answers = session.createNativeQuery("SELECT * FROM Answers WHERE category_id = :categoryId", Answer.class)
                    .setParameter("categoryId", categoryId)
                    .list();
            if (!answers.isEmpty()){
                log.info("Answers with Category Id {} found sucessfully", categoryId);
            } else {
                log.warn("Answers with Category Id {} not found", categoryId);
            }
            return answers;
        } catch (Exception e){
            log.error("Error finding Answers by Category Id {}: {}", categoryId, e.getMessage(), e);
            throw e;
        }
    }
}
