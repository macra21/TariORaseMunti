 package macra.TariOraseApeMunti.repository;

import lombok.extern.log4j.Log4j2;
import macra.TariOraseApeMunti.domain.Category;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Log4j2
public class CategoryRepository extends AbstractRepository<Category, Long>{

    public CategoryRepository() {
        super(Category.class);
    }

    public Category findByName(String name){
        log.info("Finding Category by name {}", name);
        try (Session session = sessionFactory.openSession()) {
            Category category = session.createNativeQuery("SELECT * FROM Categories WHERE name = :name", Category.class)
                    .setParameter("name", name)
                    .uniqueResult();
            if (category != null) {
                log.info("Category with name {} found sucessfully", name);
            } else {
                log.warn("Category with name {} not found", name);
            }
            return category;
        } catch (Exception e) {
            log.error("Error finding category with name {}: {}", name, e.getMessage(), e);
            throw e;
        }
    }

    public List<Category> findRandomN(Integer N){
        log.info("Finding random {} categories", N);
        try (Session session = sessionFactory.openSession()) {
            List<Category> categories = session.createNativeQuery("SELECT * FROM Categories ORDER BY RAND() LIMIT :N", Category.class)
                    .setParameter("N", N)
                    .getResultList();
            if (!categories.isEmpty()) {
                log.info("Random {} categories found sucessfully", N);
            } else {
                log.warn("Random {} categories not found", N);
            }
            return categories;
        } catch (Exception e) {
            log.error("Error finding random categories: {}", e.getMessage(), e);
            throw e;
        }
    }
}
