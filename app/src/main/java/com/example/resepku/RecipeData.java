package com.example.resepku;

import java.util.ArrayList;
import java.util.List;

public class RecipeData {

    public static List<Recipe> getRecipes() {

        List<Recipe> recipes = new ArrayList<>();

        recipes.add(new Recipe(
                1, "Nasi Goreng", "Masakan Indonesia",
                "Nasi goreng sederhana dengan bumbu khas Indonesia.",
                R.drawable.img_nasi_goreng,
                "1 piring nasi putih\n2 siung bawang putih\n1 butir telur\nKecap manis\nGaram dan minyak goreng",
                "1. Haluskan bawang putih.\n2. Tumis bawang hingga harum.\n3. Masukkan telur dan orak-arik.\n4. Masukkan nasi dan kecap.\n5. Aduk hingga matang dan sajikan."
        ));

        recipes.add(new Recipe(
                2, "Rendang", "Masakan Indonesia",
                "Olahan daging sapi dengan bumbu rempah khas Minang.",
                R.drawable.img_rendang,
                "500 gram daging sapi\nSantan kelapa\nBawang merah dan putih\nCabai merah\nJahe, lengkuas, dan serai\nGaram secukupnya",
                "1. Haluskan semua bumbu.\n2. Tumis bumbu hingga harum.\n3. Masukkan santan dan daging sapi.\n4. Masak dengan api kecil sambil diaduk.\n5. Masak hingga daging empuk dan bumbu mengering."
        ));

        recipes.add(new Recipe(
                3, "Soto Ayam", "Makanan Berkuah",
                "Soto ayam dengan kuah gurih dan rempah pilihan.",
                R.drawable.img_soto_ayam,
                "250 gram daging ayam\n1 liter air\nBawang putih dan merah\nKunyit dan jahe\nSerai dan daun salam\nGaram secukupnya",
                "1. Rebus ayam hingga matang.\n2. Haluskan dan tumis bumbu.\n3. Masukkan bumbu ke dalam kuah.\n4. Suwir daging ayam.\n5. Sajikan soto dengan pelengkap."
        ));

        recipes.add(new Recipe(
                4, "Bakso", "Makanan Berkuah",
                "Bakso daging sapi yang disajikan dengan kuah hangat.",
                R.drawable.img_bakso,
                "250 gram daging sapi giling\nTepung tapioka\nBawang putih\nGaram dan merica\nAir secukupnya",
                "1. Campurkan daging dan bumbu.\n2. Tambahkan tepung tapioka.\n3. Bentuk adonan menjadi bulatan.\n4. Rebus hingga bakso mengapung dan matang.\n5. Sajikan dengan kuah."
        ));

        recipes.add(new Recipe(
                5, "Ayam Goreng", "Gorengan",
                "Ayam goreng berbumbu yang gurih dan renyah.",
                R.drawable.img_ayam_goreng,
                "500 gram daging ayam\nBawang putih\nKunyit\nKetumbar\nGaram dan minyak goreng",
                "1. Haluskan bumbu.\n2. Lumuri ayam dengan bumbu.\n3. Ungkep ayam hingga matang.\n4. Panaskan minyak.\n5. Goreng ayam hingga kecokelatan."
        ));

        recipes.add(new Recipe(
                6, "Tempe Goreng", "Gorengan",
                "Tempe goreng sederhana dengan rasa gurih.",
                R.drawable.img_tempe_goreng,
                "1 papan tempe\n2 siung bawang putih\nKetumbar\nGaram\nAir secukupnya\nMinyak goreng",
                "1. Potong tempe sesuai selera.\n2. Haluskan bawang putih dan ketumbar.\n3. Campurkan bumbu dengan air dan garam.\n4. Rendam tempe sebentar.\n5. Goreng hingga matang."
        ));

        recipes.add(new Recipe(
                7, "Ayam Balado", "Makanan Pedas",
                "Ayam dengan sambal balado khas Indonesia.",
                R.drawable.img_ayam_balado,
                "500 gram daging ayam\nCabai merah\nBawang merah\nBawang putih\nTomat\nGaram dan minyak goreng",
                "1. Goreng ayam hingga matang.\n2. Haluskan cabai dan bumbu.\n3. Tumis bumbu hingga harum.\n4. Masukkan ayam goreng.\n5. Aduk hingga bumbu merata."
        ));

        recipes.add(new Recipe(
                8, "Seblak", "Makanan Pedas",
                "Seblak dengan bumbu kencur dan cita rasa pedas.",
                R.drawable.img_seblak,
                "Kerupuk mentah\n1 butir telur\nBawang putih\nCabai rawit\nKencur\nAir dan garam secukupnya",
                "1. Rendam kerupuk hingga lunak.\n2. Haluskan bawang putih, cabai, dan kencur.\n3. Tumis bumbu hingga harum.\n4. Masukkan telur dan kerupuk.\n5. Tambahkan air dan masak hingga matang."
        ));

        return recipes;
    }
}
