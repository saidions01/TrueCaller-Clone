package com.example.gestioncontact;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;

import com.example.gestioncontact.db.ContactRepository;

public class Affiche extends AppCompatActivity {


    private SearchView search ;
    private ListView liste;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affiche);


        search = findViewById(R.id.SV_recherche_affichage);
        liste = findViewById(R.id.LV_liste_affichage);


        ContactRepository repo = new ContactRepository(Affiche.this);
        ArrayAdapter ad = new ArrayAdapter(Affiche.this, android.R.layout.simple_list_item_1, repo.getAll());

        liste.setAdapter(ad);

        search.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                ad.getFilter().filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                ad.getFilter().filter(newText);
                return false;
            }
        });

        liste.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Get selected contact string
                Contact selectedContact = (Contact) parent.getItemAtPosition(position);

                // Suppose listContact contains entries like "Name - Pseudo - Phone"
                // You can parse them if needed:
                String name = selectedContact.getNom();
                String pseudo = selectedContact.getPseudo();
                String phone = selectedContact.getNumero();

                // Open ViewContact activity with selected data
                Intent intent = new Intent(Affiche.this, ViewContact.class);
                intent.putExtra("contact_name", name);
                intent.putExtra("contact_pseudo", pseudo);
                intent.putExtra("contact_phone", phone);
                startActivity(intent);
            }
        });


    }


}