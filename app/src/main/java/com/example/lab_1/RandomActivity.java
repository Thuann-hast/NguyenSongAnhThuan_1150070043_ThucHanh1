package com.example.lab_1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Random;

public class RandomActivity extends AppCompatActivity {

    ImageView imgDice;
    TextView txtNumber;
    Button btnRandom;
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_random);

        imgDice = findViewById(R.id.imgDice);
        txtNumber = findViewById(R.id.txtNumber);
        btnRandom = findViewById(R.id.btnRandom);

        // Khi nhấn nút, hiển thị xúc xắc thay vì số
        btnRandom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hienXucXac();  // ✅ Gọi hàm hiển thị xúc xắc
            }
        });
    }

    // Hiển thị xúc xắc 6 mặt
    private void hienXucXac() {
        int so = random.nextInt(6) + 1; // random 1-6
        int hinh = 0;

        switch (so) {
            case 1: hinh = R.drawable.dice1; break;
            case 2: hinh = R.drawable.dice2; break;
            case 3: hinh = R.drawable.dice3; break;
            case 4: hinh = R.drawable.dice4; break;
            case 5: hinh = R.drawable.dice5; break;
            case 6: hinh = R.drawable.dice6; break;
        }

        imgDice.setImageResource(hinh);
        imgDice.setVisibility(View.VISIBLE);
        txtNumber.setVisibility(View.GONE);
    }
}
