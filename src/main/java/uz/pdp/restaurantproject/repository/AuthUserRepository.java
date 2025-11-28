package uz.pdp.restaurantproject.repository;

import jakarta.persistence.*;
import uz.pdp.restaurantproject.criteria.BaseCriteria;
import uz.pdp.restaurantproject.model.AuthUser;

import java.util.List;
import java.util.Optional;

public class AuthUserRepository implements CrudRepository<AuthUser, String> {
    @Override
    public Optional<AuthUser> findById(String id) {
        return Optional.empty();
    }

    @Override
    public AuthUser save(AuthUser authUser) {
        return null;
    }

    @Override
    public void delete(AuthUser authUser) {

    }

    @Override
    public List<AuthUser> findAll(BaseCriteria criteria) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("restaurant_unit");
        EntityManager em = emf.createEntityManager();
        TypedQuery<AuthUser> query = em.createQuery("from AuthUser", AuthUser.class);
        List<AuthUser> resultList = query.getResultList();
        em.close();
        return resultList;
    }
}
