package com.example.gestioncontact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.checkbox.MaterialCheckBox;

public class MainActivity extends AppCompatActivity {

    //declatation des composantes
    EditText endnom , edmp;
    private Button btnval;
    private Button btnqte;
    private Button btndecon;
    private Button btnferm;
    private MaterialCheckBox cbRemember;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
        if (prefs.getBoolean("remembered", false)) {
            startActivity(new Intent(MainActivity.this, Acceuil.class));
            finish();
            return;
        }

        //recuperation des composantes

        edmp = findViewById(R.id.edemp_auth);
        endnom = findViewById(R.id.ednom);
        btnval = findViewById(R.id.btn_auth);
        btnqte = findViewById(R.id.btn_quitter);
        btndecon = findViewById(R.id.btn_acc_deconn);
        btnferm = findViewById(R.id.btn_acc_ferm);
        cbRemember = findViewById(R.id.cb_remember);
        //les ecouteurs

        btnqte.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MainActivity.this.finish();
            }
        });

        btnval.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom = endnom.getText().toString();
                String mdp = edmp.getText().toString();

                if(nom.equalsIgnoreCase("test") && mdp.equals("000")){

                    if (cbRemember != null && cbRemember.isChecked()) {
                        prefs.edit()
                                .putBoolean("remembered", true)
                                .putString("username", nom)
                                .apply();
                    }

                    Intent i = new Intent(MainActivity.this, Acceuil.class);
                    i.putExtra("USER", nom);
                    startActivity(i);
                    finish();

                }else {
                    Toast.makeText(MainActivity.this, "valeur non valide ", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}