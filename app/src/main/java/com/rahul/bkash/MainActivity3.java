package com.rahul.bkash;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    RatingBar rb_data;
    Button btn_submit;
    EditText et_data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);


        rb_data = findViewById(R.id.ratingBar);
        btn_submit = findViewById(R.id.button_login);
        et_data = findViewById(R.id.et);

        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                float ratingValue = rb_data.getRating();
                String data = "Rating: " + ratingValue;


                et_data.setText(data);


                Toast.makeText(MainActivity3.this, "Rated: " + ratingValue, Toast.LENGTH_SHORT).show();
            }
        });
    }
}