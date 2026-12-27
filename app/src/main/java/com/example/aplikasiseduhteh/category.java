package com.example.aplikasiseduhteh;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class category extends AppCompatActivity {
    private RecyclerView rvCategory;
    private TehAdapter adapter;
    private List<Teh> allTehList;
    private List<Teh> filteredList;
    private ImageView imgNotFound, btnBack;
    private TextView tvTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        // 1. Ambil Data Kategori dari Intent
        String kategoriPilihan = getIntent().getStringExtra("FILTER_KEY");

        // 2. Binding View
        tvTitle = findViewById(R.id.tv_title_category);
        rvCategory = findViewById(R.id.rv_category_result);
        imgNotFound = findViewById(R.id.img_not_found_cat);
        btnBack = findViewById(R.id.btn_back_category);
        SearchView searchView = findViewById(R.id.search_bar_category);
        if (kategoriPilihan != null) {
            tvTitle.setText("Teh " + kategoriPilihan);
        }

        // 3. Setup RecyclerView
        rvCategory.setLayoutManager(new GridLayoutManager(this, 2));

        // 4. Inisialisasi DATA
        initData();

        // 5. Filter Data berdasarkan Kategori
        filteredList = new ArrayList<>();
        if (kategoriPilihan != null) {
            for (Teh t : allTehList) {
                if (t.getKategori().equalsIgnoreCase(kategoriPilihan)) {
                    filteredList.add(t);
                }
            }
        }

        adapter = new TehAdapter(this, filteredList);
        rvCategory.setAdapter(adapter);

        // 6. Tombol Back
        btnBack.setOnClickListener(v -> finish());

        // 7. Search dalam Kategori
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                List<Teh> searchResult = new ArrayList<>();
                for (Teh item : filteredList) {
                    if (item.getNama().toLowerCase().contains(newText.toLowerCase())) {
                        searchResult.add(item);
                    }
                }

                if (searchResult.isEmpty()) {
                    rvCategory.setVisibility(View.GONE);
                    imgNotFound.setVisibility(View.VISIBLE);
                } else {
                    rvCategory.setVisibility(View.VISIBLE);
                    imgNotFound.setVisibility(View.GONE);
                    adapter.filterList(searchResult);
                }
                return true;
            }
        });
    }

    private void initData() {
        allTehList = new ArrayList<>();
        allTehList.add(new Teh("Teh Hijau Sencha", "50.000", "Segar dan aromatik.", R.drawable.teh1, R.drawable.img_teh1, 50, "Hijau"));
        allTehList.add(new Teh("Teh Hijau Long Jing", "90.000", "Rasa lembut dan manis.", R.drawable.teh2, R.drawable.img_teh2, 50, "Hijau"));
        allTehList.add(new Teh("Teh Hijau Bancha", "40.000", "Kaya mineral.", R.drawable.teh3, R.drawable.img_teh3, 40, "Hijau"));
        allTehList.add(new Teh("Teh Buah", "50.000", "Rasa segar.", R.drawable.teh4, R.drawable.img_teh4, 70, "Buah"));
        allTehList.add(new Teh("Teh Herbal Rosehip", "55.000", "Antioksidan.", R.drawable.teh5, R.drawable.img_teh5, 90, "Herbal"));
        allTehList.add(new Teh("Teh Hitam Da Hong Pao", "150.000", "Aroma kuat.", R.drawable.teh6, R.drawable.img_teh6, 40, "Merah"));
        allTehList.add(new Teh("Teh Putih Shao Mei", "70.000", "Earthy.", R.drawable.teh7, R.drawable.img_teh7, 40, "Wangi"));
        allTehList.add(new Teh("Teh Hijau neddle", "270.000", "Lembut.", R.drawable.teh8, R.drawable.img_teh8, 30, "Hijau"));
        allTehList.add(new Teh("Teh Putih Shao Mei", "70.000", "Earthy.", R.drawable.teh9, R.drawable.img_teh9, 40, "Wangi"));
        allTehList.add(new Teh("Teh Bai Mu Dan", "100.000", "Manis.", R.drawable.teh10, R.drawable.img_teh10, 70, "Melati"));
        allTehList.add(new Teh("Teh Bai Mu Dan", "100.000", "Manis.", R.drawable.teh11, R.drawable.img_teh11, 50, "Melati"));
        allTehList.add(new Teh("Teh Buah Spesial", "50.000", "Segar.", R.drawable.teh12, R.drawable.img_teh12, 340, "Buah"));
        allTehList.add(new Teh("Teh Herbal Rosehip Plus", "55.000", "Antioksidan.", R.drawable.teh13, R.drawable.img_teh13, 6499, "Herbal"));
        allTehList.add(new Teh("Teh Hitam Premium", "150.000", "Kuat.", R.drawable.teh14, R.drawable.img_teh14, 30, "Pahit"));
        allTehList.add(new Teh("Teh Hijau Silver", "270.000", "Premium.", R.drawable.teh15, R.drawable.img_teh15, 39, "Hijau"));
        allTehList.add(new Teh("Teh Putih Klasik", "70.000", "Khas.", R.drawable.teh16, R.drawable.img_teh16, 347, "Wangi"));
        allTehList.add(new Teh("Teh Bai Mu Dan Ori", "100.000", "Original.", R.drawable.teh17, R.drawable.img_teh17, 48, "Melati"));
        allTehList.add(new Teh("Teh Herbal Rosehip Plus", "55.000", "Antioksidan.", R.drawable.teh18, R.drawable.img_teh18, 23, "Herbal"));
        allTehList.add(new Teh("Teh Bai Mu Dan Gold", "100.000", "Emas.", R.drawable.teh19, R.drawable.img_teh19, 24, "Melati"));
        allTehList.add(new Teh("Teh Hitam Earl Grey Special", "55.000", "Spesial.", R.drawable.teh20, R.drawable.img_teh20, 34, "Pahit"));
    }
}