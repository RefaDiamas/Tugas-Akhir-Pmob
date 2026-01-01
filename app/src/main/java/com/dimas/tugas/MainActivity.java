package com.dimas.tugas;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.dimas.tugas.adapter.RecentsAdapter;
import com.dimas.tugas.adapter.TopPlacesAdapter;
import com.dimas.tugas.model.RecentsData;
import com.dimas.tugas.model.TopPlacesData;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recentRecycler, topPlacesRecycler;
    RecentsAdapter recentsAdapter;
    TopPlacesAdapter topPlacesAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bagian di dalam onCreate MainActivity
        List<RecentsData> recentsDataList = new ArrayList<>();
// Pastikan R.drawable.BROMO dan bgrajaampat sudah ada di folder drawable
        // Di MainActivity.java
        // Daftar Destinasi di MainActivity.java
        recentsDataList = new ArrayList<>();

        recentsDataList.add(new RecentsData("Raja Ampat", "Indonesia", "Start 100.000", R.drawable.bgrajaampat,
                "Raja Ampat adalah surga tersembunyi di Papua Barat Daya yang terkenal sebagai pusat keanekaragaman hayati laut dunia dengan pulau-pulau karst yang ikonik dan air laut yang jernih."));

        recentsDataList.add(new RecentsData("Gunung Bromo", "Indonesia", "Start 150.000", R.drawable.bromo,
                "Gunung Bromo menawarkan lautan pasir yang luas dan keindahan matahari terbit yang tak terlupakan di Jawa Timur. Anda bisa menikmati perjalanan menggunakan mobil Jeep menuju kawah aktif."));

        recentsDataList.add(new RecentsData("Borobudur", "Indonesia", "Start 50.000", R.drawable.borobudur,
                "Candi Borobudur adalah candi Budha terbesar di dunia yang merupakan warisan budaya UNESCO yang megah. Terletak di Magelang, candi ini memiliki relief yang sangat mendetail."));

        recentsDataList.add(new RecentsData("Labuan Bajo", "Indonesia", "Start 5.000.000", R.drawable.labuan,
                "Nikmati keindahan Pulau Komodo, pemandangan dari Bukit Amelia, dan pantai pink yang ikonik di wilayah Nusa Tenggara Timur. Destinasi impian bagi para penyelam."));

        setRecentRecycler(recentsDataList);

        setRecentRecycler(recentsDataList);

        // --- DATA DUMMY TOP PLACES ---
        List<TopPlacesData> topPlacesDataList = new ArrayList<>();
        topPlacesDataList.add(new TopPlacesData("Raja Ampat", "Papua Barat", "Rp 1.500.000", R.drawable.bgrajaampat));
        topPlacesDataList.add(new TopPlacesData("Borobudur", "Magelang", "Rp 50.000", R.drawable.borobudur));
        topPlacesDataList.add(new TopPlacesData("Bromo", "Jawa Timur", "Rp 150.000", R.drawable.bromo));

        setTopPlacesRecycler(topPlacesDataList);

        // --- LOGIKA NAVIGASI BAWAH (UPDATE BARU) ---
        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        ImageView btnHome = findViewById(R.id.btn_home);
        ImageView btnProfile = findViewById(R.id.btn_profile);
        ImageView btnFlights = findViewById(R.id.btn_flights);
        ImageView btnHotel = findViewById(R.id.btn_hotel);

        // Navigasi ke Halaman Profil
        if (btnProfile != null) {
            btnProfile.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            });
        }

        // Navigasi ke Halaman Booking (Pesawat)
        if (btnFlights != null) {
            btnFlights.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, BookingSelectionActivity.class);
                startActivity(intent);
            });
        }

        // Navigasi ke Halaman Booking (Hotel)
        if (btnHotel != null) {
            btnHotel.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, BookingSelectionActivity.class);
                startActivity(intent);
            });
        }

        // Tombol Home biasanya hanya merefresh atau tidak melakukan apa-apa jika sudah di Main
        if (btnHome != null) {
            btnHome.setOnClickListener(v -> {
                // Tetap di sini
            });
        }
    }

    private void setRecentRecycler(List<RecentsData> recentsDataList){
        recentRecycler = findViewById(R.id.recent_recycler);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false);
        recentRecycler.setLayoutManager(layoutManager);
        recentsAdapter = new RecentsAdapter(this, recentsDataList);
        recentRecycler.setAdapter(recentsAdapter);
    }

    private void setTopPlacesRecycler(List<TopPlacesData> topPlacesDataList){
        topPlacesRecycler = findViewById(R.id.top_places_recycler);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this, RecyclerView.VERTICAL, false);
        topPlacesRecycler.setLayoutManager(layoutManager);
        topPlacesAdapter = new TopPlacesAdapter(this, topPlacesDataList);
        topPlacesRecycler.setAdapter(topPlacesAdapter);
    }
}