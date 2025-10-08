package com.example.gestioncontact;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

public class SplashScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
                boolean remembered = prefs.getBoolean("remembered", false);
                Intent intent = new Intent(SplashScreen.this, remembered ? Acceuil.class : MainActivity.class);
                startActivity(intent);
                finish();
            }
        }, 1500);
    }



}