package com.example.gestioncontact.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.gestioncontact.Contact;

import java.util.ArrayList;
import java.util.List;

public class ContactRepository {

    private final ContactDbHelper helper;

    public ContactRepository(Context ctx) {
        this.helper = new ContactDbHelper(ctx.getApplicationContext());
    }

    public long add(Contact contact) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(ContactDbHelper.C_NAME, contact.nom);
        cv.put(ContactDbHelper.C_PSEUDO, contact.pseudo);
        cv.put(ContactDbHelper.C_PHONE, contact.numero);
        return db.insert(ContactDbHelper.T_CONTACT, null, cv);
    }

    public List<Contact> getAll() {
        SQLiteDatabase db = helper.getReadableDatabase();
        List<Contact> out = new ArrayList<>();
        Cursor c = db.query(ContactDbHelper.T_CONTACT, null, null, null, null, null, ContactDbHelper.C_NAME + " ASC");
        try {
            while (c.moveToNext()) {
                String name = c.getString(c.getColumnIndexOrThrow(ContactDbHelper.C_NAME));
                String pseudo = c.getString(c.getColumnIndexOrThrow(ContactDbHelper.C_PSEUDO));
                String phone = c.getString(c.getColumnIndexOrThrow(ContactDbHelper.C_PHONE));
                out.add(new Contact(name, pseudo, phone));
            }
        } finally {
            c.close();
        }
        return out;
    }

    public int updateByPhone(String oldPhone, Contact updated) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(ContactDbHelper.C_NAME, updated.nom);
        cv.put(ContactDbHelper.C_PSEUDO, updated.pseudo);
        cv.put(ContactDbHelper.C_PHONE, updated.numero);
        return db.update(ContactDbHelper.T_CONTACT, cv, ContactDbHelper.C_PHONE + "=?", new String[]{oldPhone});
    }

    public int deleteByPhone(String phone) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete(ContactDbHelper.T_CONTACT, ContactDbHelper.C_PHONE + "=?", new String[]{phone});
    }
}




