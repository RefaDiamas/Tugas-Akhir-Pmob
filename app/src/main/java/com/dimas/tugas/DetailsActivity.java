package com.dimas.tugas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        // 1. Inisialisasi
        TextView tvTitle = findViewById(R.id.textView6);
        ImageView ivMainImage = findViewById(R.id.imageView);
        TextView tvAbout = findViewById(R.id.textView14);
        ImageView btnHome = findViewById(R.id.btn_home_details);
        Button btnBooking = findViewById(R.id.button);

        // 2. Tangkap Data
        String nama = getIntent().getStringExtra("nama_destinasi");
        int gambar = getIntent().getIntExtra("gambar_destinasi", 0);
        String deskripsi = getIntent().getStringExtra("deskripsi_destinasi");

        // 3. Pasang ke UI
        if (nama != null) tvTitle.setText(nama);
        if (gambar != 0) ivMainImage.setImageResource(gambar);
        if (deskripsi != null) tvAbout.setText(deskripsi);

        // 4. Tombol Back
        btnHome.setOnClickListener(v -> finish());

        // 5. Tombol Booking
        btnBooking.setOnClickListener(v -> {
            Intent intent = new Intent(DetailsActivity.this, BookingSelectionActivity.class);
            intent.putExtra("DESTINASI_PILIHAN", nama);
            startActivity(intent);
        });
    }
}