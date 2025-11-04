package com.example.lab_1;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText edtA, edtB;
    TextView txtKQ;
    Button btnCong, btnTru, btnNhan, btnChia, btnChiaDu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liên kết giao diện
        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        txtKQ = findViewById(R.id.txtKQ);
        btnCong = findViewById(R.id.btnCong);
        btnTru = findViewById(R.id.btnTru);
        btnNhan = findViewById(R.id.btnNhan);
        btnChia = findViewById(R.id.btnChia);
        btnChiaDu = findViewById(R.id.btnChiaDu);

        // Xử lý các nút
        btnCong.setOnClickListener(v -> tinhToan("+"));
        btnTru.setOnClickListener(v -> tinhToan("-"));
        btnNhan.setOnClickListener(v -> tinhToan("*"));
        btnChia.setOnClickListener(v -> tinhToan("/"));
        btnChiaDu.setOnClickListener(v -> tinhToan("%"));

    }


    private void tinhToan(String phep) {
        try {
            double a = Double.parseDouble(edtA.getText().toString());
            double b = Double.parseDouble(edtB.getText().toString());
            double kq = 0;

            switch (phep) {
                case "+": kq = a + b; break;
                case "-": kq = a - b; break;
                case "*": kq = a * b; break;
                case "/":
                    if (b == 0) {
                        Toast.makeText(this, "Không thể chia cho 0", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    kq = a / b;
                    break;
                case "%":
                    kq = a % b; break;
            }

            txtKQ.setText("Kết quả: " + kq);
        } catch (Exception e) {
            Toast.makeText(this, "Vui lòng nhập đủ 2 số!", Toast.LENGTH_SHORT).show();
        }

    }
}
