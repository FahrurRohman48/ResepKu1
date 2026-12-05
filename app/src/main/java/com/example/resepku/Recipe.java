
package com.example.resepku;

public class Recipe {

    private int id;
    private String name;
    private String category;
    private String description;
    private int image;
    private String ingredients;
    private String steps;

    public Recipe(int id, String name, String category,
                  String description, int image,
                  String ingredients, String steps) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.image = image;
        this.ingredients = ingredients;
        this.steps = steps;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public int getImage() {
        return image;
    }

    public String getIngredients() {
        return ingredients;
    }

    public String getSteps() {
        return steps;
    }
}
