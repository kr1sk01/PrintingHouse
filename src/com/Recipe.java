package com;

import java.util.ArrayList;
import java.util.List;

public class Recipe {
    private String name;
    private int id;
    private List<String> recipeIngredients;
    private String description;
    private double time;

    public Recipe(String name, int id, double time) {
        this.name = name;
        this.id = id;
        this.time = time;
        this.recipeIngredients = new ArrayList<>();
        this.description = "";
    }

    public Recipe(String name, int id, double time, List<String> recipeIngredients, String description) {
        this.name = name;
        this.id = id;
        this.time = time;
        this.recipeIngredients = recipeIngredients;
        this.description = description;
    }

    public String getName() {
        return this.name;
    }

    public int getId() {
        return this.id;
    }

    public double getTime() {
        return this.time;
    }

    public void cookRecipe() {
        System.out.println(this.name + "is being prepared");
    }

    @Override
    public String toString() {
        return "Recipe{" +
                "name='" + this.name + '\'' +
                ", id=" + this.id +
                ", recipeIngredients=" + this.recipeIngredients +
                ", description='" + this.description + '\'' +
                ", time=" + this.time +
                '}';
    }
}
