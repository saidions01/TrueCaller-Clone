package com.example.gestioncontact;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class Acceuil extends AppCompatActivity {


    private TextView tvusername ;
    private Button btnajout;
    private Button btnaff;

    public static  ArrayList<Contact > listContact = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_acceuil);


        tvusername = findViewById(R.id.tvuser_acceuil);
        btnajout = findViewById(R.id.btn_ajout_acceuil);
        btnaff = findViewById(R.id.btn_aff_acceuil);


        Intent x = this.getIntent();
        Bundle b = x.getExtras();
        String u = b.getString("USER");

        tvusername.setText("Acceuil de M. " + u);

        Button btnLogout = findViewById(R.id.btn_acc_deconn);
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getSharedPreferences("auth", MODE_PRIVATE).edit().clear().apply();
                Intent i = new Intent(Acceuil.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });

        btnajout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Acceuil.this, Ajout.class);

                startActivity(i);
            }
        });

        btnaff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent i = new Intent(Acceuil.this, Affiche.class);

                startActivity(i);
            }
        });




    }

}