package com.rahul.bkash;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Loginpage2 extends AppCompatActivity {

    private EditText etAccount, etPin;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_loginpage2);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        etAccount = findViewById(R.id.et_account);
        etPin = findViewById(R.id.et_pin);
        btnNext = findViewById(R.id.btn_next);


        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String accountNumber = etAccount.getText().toString().trim();
                String pin = etPin.getText().toString().trim();


                if (accountNumber.equals("01626041313") && pin.equals("3613")) {


                    Intent intent = new Intent(Loginpage2.this, MainActivity3.class);
                    startActivity(intent);
                    Toast.makeText(Loginpage2.this, "Login Sucessful", Toast.LENGTH_SHORT).show();

                } else {

                    Toast.makeText(Loginpage2.this, "Wrong pin", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}