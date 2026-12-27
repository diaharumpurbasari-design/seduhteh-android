package com.example.aplikasiseduhteh;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class notifuy extends AppCompatActivity {
    private ImageView btnBack;
    private LinearLayout layoutKosong;
    private RecyclerView rvNotif;
    private List<NotifModel> listNotif = NotifManager.listNotifikasi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifuy);

        // 1. Inisialisasi View
        btnBack = findViewById(R.id.btn_back_notif);
        layoutKosong = findViewById(R.id.layout_notif_kosong);
        rvNotif = findViewById(R.id.rv_notifikasi);

        // 2. Tombol Back
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> onBackPressed());
        }

        // 3. Setup RecyclerView
        rvNotif.setLayoutManager(new LinearLayoutManager(this));

        // 4. Jalankan pengecekan data
        checkNotification();
    }

    private void checkNotification() {
        if (listNotif == null || listNotif.isEmpty()) {
            layoutKosong.setVisibility(View.VISIBLE);
            rvNotif.setVisibility(View.GONE);
        } else {
            layoutKosong.setVisibility(View.GONE);
            rvNotif.setVisibility(View.VISIBLE);

            // Memasang Adapter
            notif adapter = new notif(listNotif);
            rvNotif.setAdapter(adapter);
        }
    }
}