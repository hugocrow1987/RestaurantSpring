package com.restaurant.service;

import com.restaurant.entity.Dish;
import com.restaurant.repository.DishRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }

    public Dish getDish(Long id) {
        return dishRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Блюдо не найдено"));
    }

    public Dish saveDish(Dish dish) {
        return dishRepository.save(dish);
    }


    public void deleteDish(Long id) {
        Dish dish = getDish(id);
        try {
            dishRepository.deleteById(id);
            dishRepository.flush();
        } catch (org.springframework.dao.DataIntegrityViolationException e) {

            dish.setAvailable(false);
            dishRepository.save(dish);
            System.out.println("Блюдо #" + id + " используется в заказах — помечено как недоступное");
        }
    }

    public Dish updateDish(Long id, Dish updated) {
        Dish dish = getDish(id);
        dish.setName(updated.getName());
        dish.setPrice(updated.getPrice());
        dish.setAvailable(updated.isAvailable());
        return dishRepository.save(dish);
    }


    public Dish toggleAvailable(Long id, boolean available) {
        Dish dish = getDish(id);
        dish.setAvailable(available);
        return dishRepository.save(dish);
    }
}