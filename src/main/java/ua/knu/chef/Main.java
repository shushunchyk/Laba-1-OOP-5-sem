package ua.knu.chef;

import ua.knu.chef.model.Cabbage;
import ua.knu.chef.model.Carrot;
import ua.knu.chef.model.Salad;
import ua.knu.chef.model.Vegetable;
import ua.knu.chef.service.ChefService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ChefService chef = new ChefService();
        Salad mySalad = new Salad("Spring Fresh");

        mySalad.addVegetable(new Cabbage(150.0));
        mySalad.addVegetable(new Carrot(100.0));
        mySalad.addVegetable(new Carrot(50.0));

        System.out.println("--- Salad Created: " + mySalad.getName() + " ---");
        
        double totalCalories = chef.calculateTotalCalories(mySalad);
        System.out.printf("Total calories: %.2f kcal\n", totalCalories);

        System.out.println("\n--- Sorting by weight ---");
        chef.sortVegetablesByWeight(mySalad);
        mySalad.getVegetables().forEach(System.out::println);

        System.out.println("\n--- Finding vegetables (20 - 30 kcal/100g) ---");
        List<Vegetable> lowCalorieVegs = chef.findVegetablesByCalorieRange(mySalad, 20.0, 30.0);
        lowCalorieVegs.forEach(System.out::println);
    }
}
