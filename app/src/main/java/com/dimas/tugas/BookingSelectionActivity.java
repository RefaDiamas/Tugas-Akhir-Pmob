package com.dimas.tugas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

public class BookingSelectionActivity extends AppCompatActivity {
    private DatabaseReference mDatabase;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_selection);

        // Firebase Setup
        mDatabase = FirebaseDatabase.getInstance("https://ta-destinasi-default-rtdb.asia-southeast1.firebasedatabase.app/")
                .getReference("RiwayatPesanan");

        final String namaDestinasi = getIntent().getStringExtra("DESTINASI_PILIHAN") != null ?
                getIntent().getStringExtra("DESTINASI_PILIHAN") : "Wisata Pilihan";

        Spinner spinnerFlight = findViewById(R.id.spinner_flight);
        Spinner spinnerHotel = findViewById(R.id.spinner_hotel);
        Button btnFinish = findViewById(R.id.btn_finish_booking);
        ImageButton btnHome = findViewById(R.id.btn_home_booking);

        // DATA DENGAN HARGA
        String[] flights = {
                "Garuda Indonesia - Rp 1.500.000",
                "Batik Air - Rp 950.000",
                "AirAsia - Rp 600.000"
        };
        String[] hotels = {
                "Grand Hyatt - Rp 2.500.000",
                "Aston Hotel - Rp 1.200.000",
                "FaveHotel - Rp 500.000"
        };

        spinnerFlight.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, flights));
        spinnerHotel.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, hotels));

        // Simpan ke Firebase
        btnFinish.setOnClickListener(v -> {
            String flight = spinnerFlight.getSelectedItem().toString();
            String hotel = spinnerHotel.getSelectedItem().toString();
            String date = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());

            HashMap<String, Object> data = new HashMap<>();
            data.put("tujuan", namaDestinasi);
            data.put("pesawat", flight);
            data.put("hotel", hotel);
            data.put("tanggal", date);

            mDatabase.push().setValue(data).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Toast.makeText(this, "Pesanan Berhasil Disimpan!", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        });

        // Navigasi ke Home
        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }
}