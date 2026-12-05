package com.example.resepku;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class FavoritesFragment extends Fragment {

    private RecyclerView rvFavorites;
    private TextView tvEmptyFavorites;

    public FavoritesFragment() {
        // Konstruktor kosong untuk Fragment
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_favorites,
                container,
                false
        );

        // Menghubungkan komponen XML
        rvFavorites = view.findViewById(R.id.rvFavorites);
        tvEmptyFavorites = view.findViewById(R.id.tvEmptyFavorites);

        // Mengatur tampilan daftar resep
        rvFavorites.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        // Memuat ulang daftar setiap halaman Favorit dibuka
        loadFavoriteRecipes();
    }

    private void loadFavoriteRecipes() {

        // Mengambil ID resep yang tersimpan
        FavoritesManager favoritesManager =
                new FavoritesManager(requireContext());

        Set<String> favoriteIds =
                favoritesManager.getFavoriteIds();

        // Mengambil seluruh data resep
        List<Recipe> allRecipes = RecipeData.getRecipes();

        List<Recipe> favoriteRecipes = new ArrayList<>();

        // Memilih resep berdasarkan ID favorit
        for (Recipe recipe : allRecipes) {

            if (favoriteIds.contains(
                    String.valueOf(recipe.getId()))) {

                favoriteRecipes.add(recipe);
            }
        }

        // Memeriksa apakah daftar favorit kosong
        if (favoriteRecipes.isEmpty()) {

            rvFavorites.setVisibility(View.GONE);
            tvEmptyFavorites.setVisibility(View.VISIBLE);

        } else {

            rvFavorites.setVisibility(View.VISIBLE);
            tvEmptyFavorites.setVisibility(View.GONE);

            // Menampilkan resep favorit
            RecipeAdapter adapter =
                    new RecipeAdapter(favoriteRecipes);

            rvFavorites.setAdapter(adapter);
        }
    }
}
