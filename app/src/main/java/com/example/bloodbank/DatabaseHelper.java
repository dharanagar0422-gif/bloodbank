package com.example.bloodbank;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "BloodBank.db";
    private static final int DATABASE_VERSION = 7;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, fullName TEXT, bloodGroup TEXT, email TEXT UNIQUE, password TEXT)");
        db.execSQL("CREATE TABLE requests (id INTEGER PRIMARY KEY AUTOINCREMENT, requesterName TEXT, bloodGroup TEXT, unitsNeeded INTEGER, contactInfo TEXT)");
        db.execSQL("CREATE TABLE donations (id INTEGER PRIMARY KEY AUTOINCREMENT, userEmail TEXT, bloodGroup TEXT, donationDate TEXT, location TEXT)");
        db.execSQL("CREATE TABLE donors_table (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, blood_group TEXT, location TEXT, phone TEXT, email TEXT UNIQUE)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS requests");
        db.execSQL("DROP TABLE IF EXISTS donations");
        db.execSQL("DROP TABLE IF EXISTS donors_list");
        db.execSQL("DROP TABLE IF EXISTS donors_table");
        onCreate(db);
    }

    // --- User Methods ---
    public boolean insertUser(String fullName, String bloodGroup, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("fullName", fullName);
        values.put("bloodGroup", bloodGroup);
        values.put("email", email);
        values.put("password", password);
        return db.insert("users", null, values) != -1;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email=? AND password=?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public Cursor getUserDetails(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM users WHERE email=?", new String[]{email});
    }

    public Cursor getAllUsers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM users", null);
    }

    public boolean deleteUser(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("users", "email=?", new String[]{email}) > 0;
    }

    // --- Donor Methods ---
    public boolean registerDonor(String name, String email, String blood, String location, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("blood_group", blood);
        values.put("location", location);
        values.put("phone", phone);
        return db.replace("donors_table", null, values) != -1;
    }

    public boolean addDonor(String name, String bloodGroup, String location, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("blood_group", bloodGroup);
        values.put("location", location);
        values.put("phone", phone);
        return db.insert("donors_table", null, values) != -1;
    }

    public Cursor getAvailableDonors(String bloodGroup) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM donors_table WHERE blood_group=?", new String[]{bloodGroup});
    }

    public Cursor getAllDonors() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM donors_table", null);
    }

    public boolean deleteDonor(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("donors_table", "email=?", new String[]{email}) > 0;
    }

    // --- Donation Methods ---
    public boolean addDonation(String email, String blood, String date, String location) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("userEmail", email);
        values.put("bloodGroup", blood);
        values.put("donationDate", date);
        values.put("location", location);
        return db.insert("donations", null, values) != -1;
    }

    public Cursor getDonationHistory(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM donations WHERE userEmail=? ORDER BY id DESC", new String[]{email});
    }

    // --- Request Methods ---
    public boolean insertRequest(String name, String blood, int units, String contact) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("requesterName", name);
        values.put("bloodGroup", blood);
        values.put("unitsNeeded", units);
        values.put("contactInfo", contact);
        return db.insert("requests", null, values) != -1;
    }

    public Cursor getAllRequests() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM requests ORDER BY id DESC", null);
    }

    public boolean deleteRequest(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("requests", "id=?", new String[]{String.valueOf(id)}) > 0;
    }

    // --- Admin Dashboard Stats ---
    public int getUsersCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM users", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getDonorsCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM donors_table", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getRequestsCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM requests", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }
}