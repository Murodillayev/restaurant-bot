package uz.pdp.restaurantproject.service;

import uz.pdp.restaurantproject.criteria.BaseCriteria;
import uz.pdp.restaurantproject.mapper.FoodMapper;
import uz.pdp.restaurantproject.model.Food;
import uz.pdp.restaurantproject.model.dto.DataDto;
import uz.pdp.restaurantproject.model.dto.FoodCreateDto;
import uz.pdp.restaurantproject.model.dto.FoodDto;
import uz.pdp.restaurantproject.repository.FoodRepository;
import uz.pdp.restaurantproject.repository.FoodRepositoryInMem;

import java.util.List;

public class FoodService extends AbstractService<FoodRepository, FoodMapper> {

    private static FoodService instance;


    public FoodService() {
        super(FoodRepositoryInMem.getInstance(), FoodMapper.getInstance());
    }

    public static FoodService getInstance() {
        if (instance == null) {
            instance = new FoodService();
        }
        return instance;
    }

    public DataDto<List<FoodDto>> getAll(BaseCriteria criteria) {
        List<Food> foods = repository.findAll(criteria);
        List<FoodDto> foodList = mapper.toDto(foods);
        return new DataDto<>(foodList, 0);
    }

    public void delete(String id) {

    }

    public void create(FoodCreateDto dto) {
        Food food = mapper.fromDto(dto);
        repository.save(food);
    }
}
