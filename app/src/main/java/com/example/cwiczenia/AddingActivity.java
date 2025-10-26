package com.example.cwiczenia;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class AddingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adding);

        EditText et1 = findViewById(R.id.etNumber1);
        EditText et2 = findViewById(R.id.etNumber2);
        Button btnAdd = findViewById(R.id.btnAdd);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAdd.setOnClickListener(v -> {
            try {
                double n1 = Double.parseDouble(et1.getText().toString());
                double n2 = Double.parseDouble(et2.getText().toString());
                double sum = n1 + n2;
                tvResult.setText("Wynik: " + sum);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Podaj obie liczby!", Toast.LENGTH_SHORT).show();
            }
        });

        Button btnBackMain = findViewById(R.id.btnBackMain);

        btnBackMain.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        });
    }
}
