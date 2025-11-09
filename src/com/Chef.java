package com;

public class Chef {
    private String name;
    private RecipeBook recipeBook;

    public Chef(String name, RecipeBook recipeBook)
    {
        this.name = name;
        this.recipeBook = recipeBook;
    }

    public String getName() {
        return this.name;
    }

    public RecipeBook getRecipeBook() {
        return this.recipeBook;
    }

    // Task 5
    public void startCooking(int numberОfRecipes) {

    }

    @Override
    public String toString() {
        return "Chef{" +
                "name='" + this.name + '\'' +
                ", recipeBook=" + this.recipeBook +
                '}';
    }
}
