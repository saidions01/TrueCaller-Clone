package com.example.gestioncontact;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

public class ViewContact extends AppCompatActivity {
    private ImageView imageView;
    private TextView name, pseudoVC, phNumberVC;
    private MaterialButton btnEditVC, btnDeleteVC, btnCloseVC;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_contact);

        imageView = findViewById(R.id.imageView);
        name = findViewById(R.id.name);
        pseudoVC = findViewById(R.id.pseudo_VC);
        phNumberVC = findViewById(R.id.phNumber_VC);

        btnEditVC = findViewById(R.id.btnEdit_VC);
        btnDeleteVC = findViewById(R.id.btnDelete_VC);
        btnCloseVC = findViewById(R.id.btnClose_VC);

        String contactName = getIntent().getStringExtra("contact_name");
        String contactPseudo = getIntent().getStringExtra("contact_pseudo");
        String contactPhone = getIntent().getStringExtra("contact_phone");

        name.setText(contactName);
        pseudoVC.setText(contactPseudo);
        phNumberVC.setText(contactPhone);


        btnEditVC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Toast.makeText(ViewContact.this, "Edit clicked", Toast.LENGTH_SHORT).show();

                Intent editIntent = new Intent(ViewContact.this, EditContact.class);
                editIntent.putExtra("contact_name", name.getText().toString());
                editIntent.putExtra("contact_pseudo", pseudoVC.getText().toString());
                editIntent.putExtra("contact_phone", phNumberVC.getText().toString());
                startActivity(editIntent);
            }
        });

        btnDeleteVC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ViewContact.this, "Delete clicked", Toast.LENGTH_SHORT).show();
                // TODO: Show confirmation dialog before deleting contact from the table
            }
        });

        btnCloseVC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ViewContact.this, "Close clicked", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

    }








}