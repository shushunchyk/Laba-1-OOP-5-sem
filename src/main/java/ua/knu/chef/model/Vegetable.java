package ua.knu.chef.model;

public abstract class Vegetable {
    private String name;
    private double caloriesPer100g;
    private double weightInGrams;

    public Vegetable(String name, double caloriesPer100g, double weightInGrams) {
        this.name = name;
        this.caloriesPer100g = caloriesPer100g;
        this.weightInGrams = weightInGrams;
    }

    public String getName() { return name; }
    public double getCaloriesPer100g() { return caloriesPer100g; }
    public double getWeightInGrams() { return weightInGrams; }

    // Поліморфний метод, який можна перевизначити
    public double getTotalCalories() {
        return (caloriesPer100g * weightInGrams) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("%s (%.1fg, %.1f kcal/100g)", name, weightInGrams, caloriesPer100g);
    }
}
