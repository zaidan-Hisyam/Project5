package com.example.project5;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class secondActivity extends AppCompatActivity {
    private TextView texthitung, texthasil;
    String hitung;
    Double hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        texthitung = findViewById(R.id.texthitung);
        texthasil = findViewById(R.id.texthasil);

        Intent intent = getIntent();
        if(intent.hasExtra(MainActivity.EXTRA_HITUNG)) {
            hitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
            texthitung.setText(hitung+"=");
        }
        if(intent.hasExtra(MainActivity.EXTRA_HASIL)) {
            hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL, 0);
            if(hitung.contains("/")){
            texthasil.setText(hasil+"");
        }else{
            texthasil.setText((int)hasil.doubleValue()+"");
        }

    }
}}