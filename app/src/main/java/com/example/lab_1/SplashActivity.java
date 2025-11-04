package com.example.lab_1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.Random;

public class SplashActivity extends AppCompatActivity {

    // Danh sách màu nền
    int[] mauNen = {
            R.color.purple_700,
            R.color.teal_700,
            R.color.purple_500,
            R.color.teal_200,
            android.R.color.holo_blue_light,
            android.R.color.holo_orange_light
    };

    // Danh sách icon (bạn có thể đổi thành hình khác trong drawable)
    int[] hinhConVat = {
            R.drawable.ic_penguin,
            R.drawable.ic_star,
            R.drawable.ic_email,
            R.drawable.ic_phone
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Liên kết giao diện
        LinearLayout layout = findViewById(R.id.layoutSplash);
        ImageView img = findViewById(R.id.imgAnimal);

        // Random màu và icon
        Random random = new Random();
        int mauNgauNhien = mauNen[random.nextInt(mauNen.length)];
        int hinhNgauNhien = hinhConVat[random.nextInt(hinhConVat.length)];

        // Đặt vào giao diện
        layout.setBackgroundResource(mauNgauNhien);
        img.setImageResource(hinhNgauNhien);
    }
}
