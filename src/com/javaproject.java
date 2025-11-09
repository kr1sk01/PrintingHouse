package com;
import java.util.*;

public class javaproject {


    public static void main(String[] args){

        List<String> recipeIngredients = new ArrayList<>();

        recipeIngredients.add("eggs");
        recipeIngredients.add("salt");

        Recipe recipe = new Recipe("Recipe 1",1,2.1231);
        Recipe recipe3 = new Recipe("Recipe 3",3,2.122121);
        Recipe recipe2 = new Recipe("Recipe 2",2,2.3333, recipeIngredients, "You can prepare salted eggs");
        System.out.println(recipe.toString());
        System.out.println(recipe2.toString());
        RecipeBook recipeBook = new RecipeBook("Book1");


        recipeBook.addRecipe(recipe);
        recipeBook.addRecipe(recipe2);
        recipeBook.addRecipe(recipe3);

        recipeBook.saveRecipesInFile("recipes.txt");

    }
}
