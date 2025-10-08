package com.example.gestioncontact;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class EditContact extends AppCompatActivity {


    private EditText etName, etPseudo, etPhone;
    private MaterialButton btnSave;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_contact);


        etName = findViewById(R.id.etName);
        etPseudo = findViewById(R.id.etPseudo);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);

        // Receive data from ViewContact
        Intent intent = getIntent();
        String name = intent.getStringExtra("contact_name");
        String pseudo = intent.getStringExtra("contact_pseudo");
        String phone = intent.getStringExtra("contact_phone");

        etName.setText(name);
        etPseudo.setText(pseudo);
        etPhone.setText(phone);


        btnSave.setOnClickListener(v -> {
            // Simulate saving changes
            Toast.makeText(EditContact.this, "Contact updated successfully!", Toast.LENGTH_SHORT).show();

            // Return updated data to ViewContact
            Intent resultIntent = new Intent();
            resultIntent.putExtra("updated_name", etName.getText().toString());
            resultIntent.putExtra("updated_pseudo", etPseudo.getText().toString());
            resultIntent.putExtra("updated_phone", etPhone.getText().toString());
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}