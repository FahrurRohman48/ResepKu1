package com.example.resepku;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.*;

public class RecipeDataTest {

    private List<Recipe> recipes;

    @Before
    public void setUp() {
        recipes = RecipeData.getRecipes();
    }

    @Test
    public void recipeListContainsEightRecipes() {
        assertEquals(8, recipes.size());
    }

    @Test
    public void recipeIdsAreUnique() {

        Set<Integer> ids = new HashSet<>();

        for (Recipe recipe : recipes) {
            assertTrue(
                    "ID resep tidak boleh duplikat",
                    ids.add(recipe.getId())
            );
        }
    }

    @Test
    public void everyRecipeHasCompleteInformation() {

        for (Recipe recipe : recipes) {
            assertNotNull(recipe.getName());
            assertNotNull(recipe.getCategory());
            assertNotNull(recipe.getDescription());
            assertNotNull(recipe.getIngredients());
            assertNotNull(recipe.getSteps());

            assertFalse(recipe.getName().trim().isEmpty());
            assertFalse(recipe.getIngredients().trim().isEmpty());
            assertFalse(recipe.getSteps().trim().isEmpty());
        }
    }

    @Test
    public void everyCategoryContainsTwoRecipes() {

        int indonesia = 0;
        int berkuah = 0;
        int gorengan = 0;
        int pedas = 0;

        for (Recipe recipe : recipes) {

            if (recipe.getCategory().equals("Masakan Indonesia")) {
                indonesia++;
            } else if (recipe.getCategory().equals("Makanan Berkuah")) {
                berkuah++;
            } else if (recipe.getCategory().equals("Gorengan")) {
                gorengan++;
            } else if (recipe.getCategory().equals("Makanan Pedas")) {
                pedas++;
            }
        }

        assertEquals(2, indonesia);
        assertEquals(2, berkuah);
        assertEquals(2, gorengan);
        assertEquals(2, pedas);
    }

    @After
    public void tearDown() {
        recipes = null;
    }
}
