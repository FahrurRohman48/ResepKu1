
package com.example.resepku;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class FavoritesManager {

    private static final String PREF_NAME = "resepku_favorites";
    private static final String KEY_FAVORITES = "favorite_recipes";

    private final SharedPreferences preferences;

    public FavoritesManager(Context context) {
        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );
    }

    // Memeriksa apakah resep sudah menjadi favorit
    public boolean isFavorite(int recipeId) {

        Set<String> favorites = preferences.getStringSet(
                KEY_FAVORITES,
                new HashSet<>()
        );

        return favorites.contains(String.valueOf(recipeId));
    }

    // Menambah atau menghapus resep dari favorit
    public boolean toggleFavorite(int recipeId) {

        Set<String> favorites = new HashSet<>(
                preferences.getStringSet(
                        KEY_FAVORITES,
                        new HashSet<>()
                )
        );

        String id = String.valueOf(recipeId);

        if (favorites.contains(id)) {
            favorites.remove(id);
        } else {
            favorites.add(id);
        }

        preferences.edit()
                .putStringSet(KEY_FAVORITES, favorites)
                .apply();

        return favorites.contains(id);
    }

    // Mengambil seluruh ID resep favorit
    public Set<String> getFavoriteIds() {

        Set<String> favorites = preferences.getStringSet(
                KEY_FAVORITES,
                new HashSet<>()
        );

        return new HashSet<>(favorites);
    }
}
