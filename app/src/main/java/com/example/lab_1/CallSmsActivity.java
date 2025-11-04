package com.example.lab_1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class CallSmsActivity extends AppCompatActivity {

    EditText edtPhone, edtMessage;
    Button btnCall, btnSms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_call_sms);

        edtPhone = findViewById(R.id.edtPhone);
        edtMessage = findViewById(R.id.edtMessage);
        btnCall = findViewById(R.id.btnCall);
        btnSms = findViewById(R.id.btnSms);

        // 👉 Nút GỌI
        btnCall.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            if (phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại!", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
            startActivity(intent);
        });

        // 👉 Nút NHẮN TIN
        btnSms.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            String message = edtMessage.getText().toString().trim();

            if (phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("sms:" + phone));
            smsIntent.putExtra("sms_body", message);
            startActivity(smsIntent);
        });
    }
}
