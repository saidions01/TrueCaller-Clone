package com.example.gestioncontact.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ContactDbHelper extends SQLiteOpenHelper {
	public static final String DB_NAME = "contacts.db";
	public static final int DB_VERSION = 1;

    public static final String T_CONTACT = "contact";
    public static final String C_ID = "_id";
    public static final String C_NAME = "name";
    public static final String C_PSEUDO = "pseudo";
    public static final String C_PHONE = "phone";

    public ContactDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + T_CONTACT + " (" +
                C_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                C_NAME + " TEXT NOT NULL, " +
                C_PSEUDO + " TEXT, " +
                C_PHONE + " TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + T_CONTACT);
        onCreate(db);
    }
}


