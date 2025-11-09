package com;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.io.FileOutputStream;

public class RecipeBook {
    private String name;
    private List<Recipe> recipes;

    public RecipeBook(String name) {
        this.name = name;
        this.recipes = new ArrayList<Recipe>();
    }

    // Task 1
    public String addRecipe(Recipe recipe) {
        boolean contains = false;
        for(Recipe a : this.recipes)
        {
            if(recipe.getId() == a.getId())
                contains = true;
            else
                contains = false;
        }
        if(contains == true) {
            try {
                throw new RecipeExistsException("Recipe exitsts!");
            } catch (RecipeExistsException e) {
                e.printStackTrace();
        }
        } else
        {
            recipes.add(recipe);
            System.out.println("The recipe is added!");
        }
        return null;
    }

    // Task 2
    public void saveRecipesInFile(String filename) {
            try (FileWriter fileWriter = new FileWriter(filename);){
                for(Recipe a : this.recipes) {
                    fileWriter.write();
                    fileWriter.write("name: "+a.getName()+", ");
                    fileWriter.write("time to cook: "+a.getTime()+" % ");
                }
            }
            catch(Exception e) {
                System.out.println("An I/O Error Occured");
            }
    }


    // Task 3
    public void serializeRecipe(Recipe recipe, String filename) {

        for (Recipe a : this.recipes) {
            try (FileOutputStream fileOutputStream = new FileOutputStream(filename)) {
                String msg = "Welcome to javaTpoint!" + "name: " + a.getName() + ", " + "time to cook: " + a.getTime() + " % " + "id: " + recipe.getId() + ", ";
                byte byteArray[] = msg.getBytes(); //converting string into byte array
                fileOutputStream.write(byteArray);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }


    // Task 3
    public Recipe deserializeRecipe(String filename) {
        return null;
    }
}
