package uz.pdp.restaurantproject.service;

public class AbstractService<R, M> {
    protected R repository;
    protected M mapper;

    public AbstractService(R repository, M mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
}
