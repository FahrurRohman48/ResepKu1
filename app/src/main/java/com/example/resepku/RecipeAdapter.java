package com.example.resepku;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    private List<Recipe> recipeList;
    private List<Recipe> originalList;

    public RecipeAdapter(List<Recipe> recipeList) {
        this.recipeList = new ArrayList<>(recipeList);
        this.originalList = new ArrayList<>(recipeList);
    }

    // Menyaring resep berdasarkan nama atau kategori
    public void filterRecipes(String keyword) {
        recipeList.clear();

        String searchText = keyword.toLowerCase(Locale.ROOT).trim();

        if (searchText.isEmpty()) {
            recipeList.addAll(originalList);
        } else {
            for (Recipe recipe : originalList) {

                if (recipe.getName().toLowerCase(Locale.ROOT)
                        .contains(searchText)
                        || recipe.getCategory().toLowerCase(Locale.ROOT)
                        .contains(searchText)) {

                    recipeList.add(recipe);
                }
            }
        }

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recipe, parent, false);

        return new RecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RecipeViewHolder holder, int position) {

        Recipe recipe = recipeList.get(position);

        holder.tvRecipeName.setText(recipe.getName());
        holder.tvRecipeCategory.setText(recipe.getCategory());
        holder.tvRecipeDescription.setText(recipe.getDescription());
        holder.imgRecipe.setImageResource(recipe.getImage());

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(), DetailActivity.class);

            intent.putExtra("name", recipe.getName());
            intent.putExtra("category", recipe.getCategory());
            intent.putExtra("description", recipe.getDescription());
            intent.putExtra("image", recipe.getImage());
            intent.putExtra("ingredients", recipe.getIngredients());
            intent.putExtra("steps", recipe.getSteps());
            intent.putExtra("id", recipe.getId());

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    public static class RecipeViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgRecipe;
        TextView tvRecipeName;
        TextView tvRecipeCategory;
        TextView tvRecipeDescription;

        public RecipeViewHolder(@NonNull View itemView) {
            super(itemView);

            imgRecipe = itemView.findViewById(R.id.imgRecipe);
            tvRecipeName = itemView.findViewById(R.id.tvRecipeName);
            tvRecipeCategory = itemView.findViewById(R.id.tvRecipeCategory);
            tvRecipeDescription = itemView.findViewById(R.id.tvRecipeDescription);
        }
    }
}