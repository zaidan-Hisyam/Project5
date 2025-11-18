package com.example.project5;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText editbil1, editbil2;
    public static final String EXTRA_HITUNG = "HITUNG";
    public static final String EXTRA_HASIL = "HASIL";


    @SuppressLint("ResourceType")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editbil1 = findViewById (R.id.editbil1);
        editbil2 = findViewById (R.id.editbil2);
    }

    public void tambah(View view) {
        int bil1 = Integer.parseInt(editbil1.getText().toString());
        int bil2 = Integer.parseInt(editbil2.getText().toString());
        int hasil = bil1 + bil2;
        openSecond(bil1+"+"+bil2,hasil);
    }

    public void kurang(View view) {
        int bil1 = Integer.parseInt(editbil1.getText().toString());
        int bil2 = Integer.parseInt(editbil2.getText().toString());
        int hasil = bil1 - bil2;
        openSecond(bil1+"-"+bil2,hasil);
    }

    public void kali(View view) {
        int bil1 = Integer.parseInt(editbil1.getText().toString());
        int bil2 = Integer.parseInt(editbil2.getText().toString());
        int hasil = bil1 * bil2;
        openSecond(bil1+"*"+bil2,hasil);
    }

    public void bagi(View view) {
        int bil1 = Integer.parseInt(editbil1.getText().toString());
        int bil2 = Integer.parseInt(editbil2.getText().toString());
        int hasil = bil1 / bil2;
        openSecond(bil1+"/"+bil2,hasil);
    }

    public void openSecond(String hitung, double hasil) {
        Intent intent = new Intent(this, secondActivity.class);
        intent.putExtra(EXTRA_HITUNG, hitung);
        intent.putExtra(EXTRA_HASIL, hasil);
        startActivity(intent);
    }
}