package com.example.cwiczenia;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class CounterActivity extends AppCompatActivity {

    private int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_counter);

        TextView tvCounter = findViewById(R.id.tvCounter);
        Button btnClick = findViewById(R.id.btnClick);

        SharedPreferences pref = getSharedPreferences("test",MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        counter = pref.getInt("klikniecia", 0);
        tvCounter.setText("Kliknięcia: " + counter);

        btnClick.setOnClickListener(v -> {
            counter++;
            tvCounter.setText("Kliknięcia: " + counter);
            editor.putInt("klikniecia", counter);
            editor.apply();
        });

        Button btnBackMain = findViewById(R.id.btnBackMain);

        btnBackMain.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        });



    }
}
