public abstract class Vegetable {
  private String name;
  private souble caloriesPer100g;
  private double weightInGrams;
  public Vegetable(String name, double caloriesPer100g,double weightInGrams {
    this.name = name;
    this.caloriesPer100g = caloriesPer100g;
    this.weightInGrams = weightInGrams;
  }
  public String getName() { return name; }
  public double getCaloriesPer100g() {return caloriesPer100g; }
  public double getWeightInGrams() { return weightInGrams; }
  public double getTotalCalories() {
    return (caloriesPer100g * weightInGrams) / 100.0;
  }
