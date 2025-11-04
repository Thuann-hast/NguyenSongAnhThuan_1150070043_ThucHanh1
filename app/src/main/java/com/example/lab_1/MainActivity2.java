package com.example.lab_1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity2 extends AppCompatActivity {

    Button btnSplash, btnLoading, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Liên kết giao diện
        btnSplash = findViewById(R.id.btnSplash);
        btnLoading = findViewById(R.id.btnLoading);
        btnProfile = findViewById(R.id.btnProfile);

        // Mở Bài 1 - Splash Screen
        btnSplash.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, SplashActivity.class);
            startActivity(intent);
        });

        // Mở Bài 2 - Loading Screen
        btnLoading.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, LoadingActivity.class);
            startActivity(intent);
        });

        // Mở Bài 3 - Profile
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, ProfileActivity.class);
            startActivity(intent);
        });
    }
}
