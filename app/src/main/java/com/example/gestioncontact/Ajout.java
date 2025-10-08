package com.example.gestioncontact;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;

import com.example.gestioncontact.db.ContactRepository;

public class Ajout extends AppCompatActivity {

    private EditText ednom ;
    private EditText edpseudo ;
    private TextView edphone;
    private Button btnannul;
    private Button btnajout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout);

        ednom = findViewById(R.id.pt_nom_ajout);
        edpseudo = findViewById(R.id.pt_pseudo_ajout);
        edphone = findViewById(R.id.pt_num_ajout);
        btnannul = findViewById(R.id.btn_annuler_ajout);
        btnajout = findViewById(R.id.btn_ajout_ajout);


        btnajout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nom = ednom.getText().toString().trim();
                String pseudo = edpseudo.getText().toString().trim();
                String phone = edphone.getText().toString().trim();

                Contact contact = new Contact(nom,pseudo,phone);

                new ContactRepository(Ajout.this).add(contact);


                Toast.makeText(Ajout.this, "Success", Toast.LENGTH_SHORT).show();
                finish();



            }
        });

        btnannul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setResult(RESULT_CANCELED);
                finish();
            }
        });
    }
}