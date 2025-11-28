package uz.pdp.restaurantproject.repository;

import uz.pdp.restaurantproject.criteria.BaseCriteria;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<M, I> {

    /**
     * @param id this entity id
     * @return entity optional
     */
    Optional<M> findById(I id);

    M save(M m);

    void delete(M m);

    List<M> findAll(BaseCriteria criteria);
}
