package com.dimas.tugas;

import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.*;

public class ProfileActivity extends AppCompatActivity {
    private TextView tvStruk;
    private DatabaseReference mDatabase;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvStruk = findViewById(R.id.tv_struk_history);
        mDatabase = FirebaseDatabase.getInstance("https://ta-destinasi-default-rtdb.asia-southeast1.firebasedatabase.app/")
                .getReference("RiwayatPesanan");
        // Ambil riwayat dari Firebase secara Real-time
        mDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                StringBuilder sb = new StringBuilder();
                int i = 1;
                for (DataSnapshot ds : snapshot.getChildren()) {
                    sb.append("PESANAN #").append(i++).append("\n")
                            .append("📍 TUJUAN: ").append(ds.child("tujuan").getValue()).append("\n")
                            .append("✈️ ").append(ds.child("pesawat").getValue()).append("\n")
                            .append("🏨 ").append(ds.child("hotel").getValue()).append("\n")
                            .append("📅 ").append(ds.child("tanggal").getValue()).append("\n")
                            .append("-----------------------------\n\n");
                }
                tvStruk.setText(sb.length() > 0 ? sb.toString() : "Belum ada riwayat perjalanan.");
            }
            @Override public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
}