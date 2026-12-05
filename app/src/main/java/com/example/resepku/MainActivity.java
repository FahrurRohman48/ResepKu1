package com.example.resepku;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Menghubungkan menu navigasi dengan XML
        bottomNavigation = findViewById(R.id.bottomNavigation);


        // Mengatur perpindahan halaman
        bottomNavigation.setOnItemSelectedListener(item -> {
            Log.d("ResepKu", "Menu dipilih: " + item.getTitle());

            Fragment selectedFragment;

            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {

                selectedFragment = new HomeFragment();

            } else if (itemId == R.id.nav_favorites) {

                selectedFragment = new FavoritesFragment();

            } else if (itemId == R.id.nav_about) {

                selectedFragment = new AboutFragment();

            } else {

                return false;
            }

            // Menampilkan halaman yang dipilih
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(
                            R.id.fragment_container,
                            selectedFragment
                    )
                    .commit();

            return true;
        });

        // Menampilkan Beranda saat aplikasi pertama dibuka
        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.nav_home);
        }
    }
}
