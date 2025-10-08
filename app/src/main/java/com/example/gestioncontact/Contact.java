package com.example.gestioncontact;

public class Contact {


    public String getNom() {
        return nom;
    }

    public String getPseudo() {
        return pseudo;
    }

    public String getNumero() {
        return numero;
    }

    public String  nom ;
    public String pseudo ;
    public String numero ;


    public Contact() {
    }

    public Contact(String nom, String pseudo, String numero) {
        this.nom = nom;
        this.pseudo = pseudo;
        this.numero = numero;
    }


    @Override
    public String toString() {
        return
                 nom +
                ", " + pseudo + ':' +
                "{ +216 " + numero + "}"+ '\'' ;
    }


}
