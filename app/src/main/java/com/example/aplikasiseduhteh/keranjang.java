package com.example.aplikasiseduhteh;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

public class keranjang extends AppCompatActivity {
    RecyclerView rvCart;
    CartAdapter adapter;
    TextView tvTotal;
    LinearLayout layoutKosong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_keranjang);

        // Inisialisasi View
        rvCart = findViewById(R.id.rv_cart);
        tvTotal = findViewById(R.id.tv_total_harga);
        layoutKosong = findViewById(R.id.layout_kosong);

        // Setup RecyclerView
        rvCart.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(CartManager.keranjangList, this::updateTotal);
        rvCart.setAdapter(adapter);

        // Minta Izin Notif
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
        }

        // Navigasi Bawah
        findViewById(R.id.logohome).setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        findViewById(R.id.logopaporit).setOnClickListener(v -> {
            startActivity(new Intent(this, paporitactivity.class));
            finish();
        });

        findViewById(R.id.logoesplor).setOnClickListener(v -> {
            startActivity(new Intent(this, eksplorasi.class));
            finish();
        });

        findViewById(R.id.potopropil).setOnClickListener(v -> {
            startActivity(new Intent(this, profile.class));
            finish();
        });

        // Tombol Checkout / Bayar
        findViewById(R.id.btn_checkout).setOnClickListener(v -> {
            // Cek dulu keranjang kosong
            if (!CartManager.keranjangList.isEmpty()) {
                String judul = "Pembayaran Berhasil!";
                String pesan = "Teh lo lagi diseduh. Tunggu kurir ya!";

                // 1. Munculin di atas layar
                showNotification(judul, pesan);

                // 2. Simpan ke List buat di halaman Notifikasi
                NotifManager.listNotifikasi.add(0, new NotifModel(judul, pesan));

                // 3. Pindah ke halaman sukses
                startActivity(new Intent(this, sukses_bayar.class));

                // 4. Kosongin keranjang setelah beli
                CartManager.keranjangList.clear();
            }
        });

        updateTotal();
    }

    // munculin notif di atas layar
    private void showNotification(String title, String message) {
        String channelId = "SED_TEH_01";
        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(channelId, "Notifikasi Seduh Teh", NotificationManager.IMPORTANCE_DEFAULT);
            notificationManager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, channelId)
                .setSmallIcon(R.drawable.logohome)
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        notificationManager.notify(1, builder.build());
    }

    private void cekStatusKeranjang() {
        if (CartManager.keranjangList == null || CartManager.keranjangList.isEmpty()) {
            layoutKosong.setVisibility(View.VISIBLE);
            rvCart.setVisibility(View.GONE);
            findViewById(R.id.card_total_bayar).setVisibility(View.GONE);
        } else {
            layoutKosong.setVisibility(View.GONE);
            rvCart.setVisibility(View.VISIBLE);
            findViewById(R.id.card_total_bayar).setVisibility(View.VISIBLE);
        }
    }

    public void updateTotal() {
        int total = 0;
        for (Teh teh : CartManager.keranjangList) {
            String clean = teh.getHarga().replaceAll("[^0-9]", "");
            if (!clean.isEmpty()) {
                total += Integer.parseInt(clean);
            }
        }
        tvTotal.setText(String.format(Locale.US, "Rp %,d", total).replace(',', '.'));
        cekStatusKeranjang();
    }
}