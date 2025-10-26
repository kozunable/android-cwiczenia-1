package com.example.cwiczenia;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);

        btn1.setOnClickListener(v -> {
            startActivity(new Intent(this, CounterActivity.class));
        });

        btn2.setOnClickListener(v -> {
            startActivity(new Intent(this, AddingActivity.class));
        });

        btn3.setOnClickListener(v -> {
            startActivity(new Intent(this, GalleryActivity.class));
        });
    }
}
