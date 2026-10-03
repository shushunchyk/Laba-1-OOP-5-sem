package ua.knu.chef.model;

import java.util.ArrayList;
import java.util.List;

public class Salad {
    private String name;
    private List<Vegetable> vegetables;

    public Salad(String name) {
        this.name = name;
        this.vegetables = new ArrayList<>();
    }

    public void addVegetable(Vegetable vegetable) {
        vegetables.add(vegetable);
    }

    public List<Vegetable> getVegetables() {
        return vegetables;
    }

    public String getName() {
        return name;
    }
}
