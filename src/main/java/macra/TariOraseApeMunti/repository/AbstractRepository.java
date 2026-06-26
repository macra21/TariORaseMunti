package macra.TariOraseApeMunti.repository;

import lombok.extern.log4j.Log4j2;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

@Log4j2
@Repository
public abstract class AbstractRepository<T, ID extends Serializable> {
    @Autowired
    protected SessionFactory sessionFactory;

    protected final Class<T> clazz;

    protected AbstractRepository(Class<T> clazz) {
        this.clazz = clazz;
    }

    public void save(T entity) {
        log.info("Saving entity of type {}", clazz.getSimpleName());
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            log.info("Successfully saved entity of type {}", clazz.getSimpleName());
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            log.error("Error saving entity of type {}: {}", clazz.getSimpleName(), e.getMessage(), e);
            throw e;
        }
    }

    public void update(T entity) {
        log.info("Updating entity of type {}", clazz.getSimpleName());
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.merge(entity);
            tx.commit();
            log.info("Successfully updated entity of type {}", clazz.getSimpleName());
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            log.error("Error updating entity of type {}: {}", clazz.getSimpleName(), e.getMessage(), e);
            throw e;
        }
    }

    public void delete(T entity) {
        log.info("Deleting entity of type {}", clazz.getSimpleName());
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.remove(entity);
            tx.commit();
            log.info("Successfully deleted entity of type {}", clazz.getSimpleName());
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            log.error("Error deleting entity of type {}: {}", clazz.getSimpleName(), e.getMessage(), e);
            throw e;
        }
    }

    public T findById(ID id) {
        log.info("Finding entity of type {} by id {}", clazz.getSimpleName(), id);
        try (Session session = sessionFactory.openSession()) {
            T entity = session.get(clazz, id);
            if (entity != null) {
                log.info("Successfully found entity of type {} with id {}", clazz.getSimpleName(), id);
            } else {
                log.warn("Entity of type {} with id {} not found", clazz.getSimpleName(), id);
            }
            return entity;
        } catch (Exception e) {
            log.error("Error finding entity of type {} by id {}: {}", clazz.getSimpleName(), id, e.getMessage(), e);
            throw e;
        }
    }

    public List<T> findAll() {
        log.info("Finding all entities of type {}", clazz.getSimpleName());
        try (Session session = sessionFactory.openSession()) {
            List<T> entities = session.createQuery("from " + clazz.getName(), clazz).list();
            log.info("Successfully retrieved {} entities of type {}", entities.size(), clazz.getSimpleName());
            return entities;
        } catch (Exception e) {
            log.error("Error finding all entities of type {}: {}", clazz.getSimpleName(), e.getMessage(), e);
            throw e;
        }
    }
}
