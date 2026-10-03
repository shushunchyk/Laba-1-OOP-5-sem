package ua.knu.chef.service;

import ua.knu.chef.model.Salad;
import ua.knu.chef.model.Vegetable;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ChefService {
    
    // 1. Порахувати загальну калорійність салату
    public double calculateTotalCalories(Salad salad) {
        return salad.getVegetables().stream()
                .mapToDouble(Vegetable::getTotalCalories)
                .sum();
    }

    // 2. Сортування овочів за вагою
    public void sortVegetablesByWeight(Salad salad) {
        salad.getVegetables().sort(Comparator.comparingDouble(Vegetable::getWeightInGrams));
    }

    // 3. Знайти овочі в заданому діапазоні калорійності (на 100г)
    public List<Vegetable> findVegetablesByCalorieRange(Salad salad, double minCalories, double maxCalories) {
        return salad.getVegetables().stream()
                .filter(v -> v.getCaloriesPer100g() >= minCalories && v.getCaloriesPer100g() <= maxCalories)
                .collect(Collectors.toList());
    }
}
