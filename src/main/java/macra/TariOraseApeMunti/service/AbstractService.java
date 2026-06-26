package macra.TariOraseApeMunti.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

import macra.TariOraseApeMunti.repository.AbstractRepository;

import utils.Observer.Observable;

public abstract class AbstractService<T, ID extends Serializable> extends Observable {
    @Autowired
    protected AbstractRepository<T, ID> repository;

    public void save(T entity) { repository.save(entity); }
    public void update(T entity) { repository.update(entity); }
    public void delete(T entity) { repository.delete(entity); }
    public T findById(ID id) { return repository.findById(id); }
    public List<T> findAll() { return repository.findAll(); }
}