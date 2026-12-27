package com.example.aplikasiseduhteh;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PasswordSecur extends AppCompatActivity {

    private EditText etCurrentPassword, etNewPassword, etConfirmPassword;
    private Button btnSavePassword;
    private ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_password_secur);

        // Inisialisasi View
        etCurrentPassword = findViewById(R.id.et_current_password);
        etNewPassword = findViewById(R.id.et_new_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
        btnSavePassword = findViewById(R.id.btn_save_password);
        btnBack = findViewById(R.id.btn_back);

        // tombol back
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        // tombol simpan
        btnSavePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndSave();
            }
        });
    }

    private void validateAndSave() {
        String currentPwd = etCurrentPassword.getText().toString().trim();
        String newPwd = etNewPassword.getText().toString().trim();
        String confirmPwd = etConfirmPassword.getText().toString().trim();

        // Cek apakah ada yang kosong
        if (TextUtils.isEmpty(currentPwd) || TextUtils.isEmpty(newPwd) || TextUtils.isEmpty(confirmPwd)) {
            Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Cek panjang password baru
        if (newPwd.length() < 8) {
            etNewPassword.setError("Password minimal 8 karakter!");
            return;
        }

        // 3. Cek apakah password baru dan konfirmasi cocok
        if (!newPwd.equals(confirmPwd)) {
            etConfirmPassword.setError("Konfirmasi password tidak cocok!");
            return;
        }

        // 4. Jika semua sesuai
        saveToDatabase(currentPwd, newPwd);
    }

    private void saveToDatabase(String oldPwd, String newPwd) {
        // proses simpan
        Toast.makeText(this, "Password berhasil diperbarui!", Toast.LENGTH_LONG).show();

        // Tutup activity
        finish();
    }
}