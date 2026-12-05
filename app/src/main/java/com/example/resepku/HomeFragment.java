package com.example.resepku;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class HomeFragment extends Fragment {

    private RecyclerView rvRecipes;
    private RecipeAdapter recipeAdapter;
    private EditText etSearch;

    private Button btnIndonesia;
    private Button btnBerkuah;
    private Button btnGorengan;
    private Button btnPedas;

    public HomeFragment() {
        // Konstruktor kosong untuk Fragment
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        // Menghubungkan komponen XML
        rvRecipes = view.findViewById(R.id.rvRecipes);
        etSearch = view.findViewById(R.id.etSearch);

        btnIndonesia = view.findViewById(R.id.btnIndonesia);
        btnBerkuah = view.findViewById(R.id.btnBerkuah);
        btnGorengan = view.findViewById(R.id.btnGorengan);
        btnPedas = view.findViewById(R.id.btnPedas);

        // Menampilkan daftar resep
        rvRecipes.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        recipeAdapter = new RecipeAdapter(
                RecipeData.getRecipes()
        );

        rvRecipes.setAdapter(recipeAdapter);

        // Fitur pencarian resep
        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                recipeAdapter.filterRecipes(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Tombol kategori Masakan Indonesia
        btnIndonesia.setOnClickListener(v -> {
            etSearch.setText("Masakan Indonesia");
        });

        // Tombol kategori Makanan Berkuah
        btnBerkuah.setOnClickListener(v -> {
            etSearch.setText("Makanan Berkuah");
        });

        // Tombol kategori Gorengan
        btnGorengan.setOnClickListener(v -> {
            etSearch.setText("Gorengan");
        });

        // Tombol kategori Makanan Pedas
        btnPedas.setOnClickListener(v -> {
            etSearch.setText("Makanan Pedas");
        });

        return view;
    }
}
