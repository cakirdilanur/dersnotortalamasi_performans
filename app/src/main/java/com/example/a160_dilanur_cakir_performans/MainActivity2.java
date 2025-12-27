package com.example.a160_dilanur_cakir_performans;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.a160_dilanur_cakir_performans.databinding.ActivityMain2Binding;
import com.example.a160_dilanur_cakir_performans.databinding.ActivityMainBinding;

public class MainActivity2 extends AppCompatActivity {
    private ActivityMain2Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMain2Binding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);

        binding.btnHesapla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int not1= Integer.parseInt(binding.edNot1.getText().toString());
                int not2= Integer.parseInt(binding.edNot2.getText().toString());
                if (not1 <= 100 && not2 <= 100) {
                    int ortalama= (not1 + not2) / 2;
                    SharedPreferences sharedPreferences=getSharedPreferences("OgrenciBilgi",MODE_PRIVATE);
                    String ad= sharedPreferences.getString("ad","");
                    String soyad= sharedPreferences.getString("soyad","");
                    binding.tvSonuc.setText(ad + " " + soyad + " " + "Not Ortalaması:" + ortalama);
                }
                else {
                    binding.tvSonuc.setText("Notlar 0-100 arasında olmalıdır!");
                }
                }
            });
                binding.imageButton.setOnClickListener(v -> {
                    finish();
        });
    }
}