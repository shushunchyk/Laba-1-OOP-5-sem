package ua.knu.chef.model;

public abstract class RootVegetable extends Vegetable {
    private boolean needsPeeling;

    public RootVegetable(String name, double caloriesPer100g, double weightInGrams, boolean needsPeeling) {
        super(name, caloriesPer100g, weightInGrams);
        this.needsPeeling = needsPeeling;
    }

    public boolean isNeedsPeeling() { return needsPeeling; }
}
