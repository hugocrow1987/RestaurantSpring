package com.restaurant.controller;

import com.restaurant.entity.Dish;
import com.restaurant.service.DishService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public List<Dish> getAll() {
        return dishService.getAllDishes();
    }

    @PostMapping
    public Dish create(@RequestBody Dish dish) {
        return dishService.saveDish(dish);
    }

    @PutMapping("/{id}")
    public Dish update(@PathVariable Long id, @RequestBody Dish dish) {
        return dishService.updateDish(id, dish);
    }


    @PatchMapping("/{id}/available")
    public Dish toggleAvailable(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        return dishService.toggleAvailable(id, body.get("available"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        dishService.deleteDish(id);
    }
}