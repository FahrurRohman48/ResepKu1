package com.example.resepku;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private FavoritesManager favoritesManager;
    private Button btnFavorite;
    private int recipeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Menghubungkan komponen tampilan
        ImageView imgDetail = findViewById(R.id.imgDetail);

        TextView tvDetailName = findViewById(R.id.tvDetailName);
        TextView tvDetailCategory = findViewById(R.id.tvDetailCategory);
        TextView tvDetailDescription = findViewById(R.id.tvDetailDescription);
        TextView tvIngredients = findViewById(R.id.tvIngredients);
        TextView tvSteps = findViewById(R.id.tvSteps);

        Button btnBack = findViewById(R.id.btnBack);
        btnFavorite = findViewById(R.id.btnFavorite);
        Button btnShare = findViewById(R.id.btnShare);

        // Mengambil data resep dari Intent
        recipeId = getIntent().getIntExtra("id", -1);

        String name = getIntent().getStringExtra("name");
        String category = getIntent().getStringExtra("category");
        String description = getIntent().getStringExtra("description");
        String ingredients = getIntent().getStringExtra("ingredients");
        String steps = getIntent().getStringExtra("steps");

        int image = getIntent().getIntExtra(
                "image", R.drawable.ic_launcher_background
        );

        // Menampilkan data resep
        tvDetailName.setText(name);
        tvDetailCategory.setText(category);
        tvDetailDescription.setText(description);
        tvIngredients.setText(ingredients);
        tvSteps.setText(steps);
        imgDetail.setImageResource(image);

        // Tombol kembali
        btnBack.setOnClickListener(v -> {
            finish();
        });

        // Menghubungkan penyimpanan favorit
        favoritesManager = new FavoritesManager(this);

        // Memeriksa status favorit
        if (recipeId == -1) {
            btnFavorite.setEnabled(false);
        } else {
            updateFavoriteButton(
                    favoritesManager.isFavorite(recipeId)
            );
        }

        // Tombol favorit
        btnFavorite.setOnClickListener(v -> {

            if (recipeId == -1) {
                return;
            }

            if (favoritesManager.isFavorite(recipeId)) {

                new AlertDialog.Builder(this)
                        .setTitle("Hapus dari Favorit?")
                        .setMessage(
                                "Apakah Anda yakin ingin menghapus "
                                        + name + " dari daftar Favorit?"
                        )
                        .setNegativeButton("Batal", (dialog, which) -> {
                            dialog.dismiss();
                        })
                        .setPositiveButton("Hapus", (dialog, which) -> {

                            favoritesManager.toggleFavorite(recipeId);

                            updateFavoriteButton(false);

                            Toast.makeText(
                                    this,
                                    "Resep berhasil dihapus dari Favorit",
                                    Toast.LENGTH_SHORT
                            ).show();
                        })
                        .show();

            } else {

                favoritesManager.toggleFavorite(recipeId);

                updateFavoriteButton(true);

                Toast.makeText(
                        this,
                        "Resep ditambahkan ke Favorit",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Tombol Bagikan Resep menggunakan Implicit Intent
        btnShare.setOnClickListener(v -> {

            String shareText =
                    "RESEP " + name + "\n\n"
                            + "Kategori: " + category + "\n\n"
                            + "Deskripsi:\n" + description + "\n\n"
                            + "Bahan-bahan:\n" + ingredients + "\n\n"
                            + "Cara Memasak:\n" + steps + "\n\n"
                            + "Dibagikan melalui aplikasi ResepKu.";

            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Resep " + name
            );

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    shareText
            );

            startActivity(
                    Intent.createChooser(
                            shareIntent,
                            "Bagikan resep melalui"
                    )
            );
        });
    }

    // Mengubah tulisan tombol sesuai status favorit
    private void updateFavoriteButton(boolean isFavorite) {

        if (isFavorite) {
            btnFavorite.setText("♥ Hapus dari Favorit");
        } else {
            btnFavorite.setText("♡ Tambahkan ke Favorit");
        }
    }
}
