package com.example.cwcontactdatabaselolamphong;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "contact_details_v2"; // Đổi tên DB để tạo mới
    private static final int DATABASE_VERSION = 2; // Tăng version

    private static final String ID_COLUMN_NAME = "person_id";
    private static final String NAME_COLUMN_NAME = "name";
    private static final String DOB_COLUMN_NAME = "dob";
    private static final String EMAIL_COLUMN_NAME = "email";
    private static final String AVATAR_COLUMN_NAME = "avatar_id"; // Cột mới

    private SQLiteDatabase database;

    // SỬA LỖI: Đổi TEST thành TEXT
    private static final String DATABASE_CREATE_QUERY = String.format(
            "CREATE TABLE %s (" +
                    "%s INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "%s TEXT, " +
                    "%s TEXT, " +
                    "%s TEXT, " +
                    "%s INTEGER)",
            "contact_details", ID_COLUMN_NAME, NAME_COLUMN_NAME, DOB_COLUMN_NAME, EMAIL_COLUMN_NAME, AVATAR_COLUMN_NAME);

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        database = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(DATABASE_CREATE_QUERY);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS contact_details");
        onCreate(db);
    }

    // Cập nhật hàm insert để nhận thêm avatarId
    public long insertDetails(String name, String dob, String email, int avatarId) {
        ContentValues rowValues = new ContentValues();
        rowValues.put(NAME_COLUMN_NAME, name);
        rowValues.put(DOB_COLUMN_NAME, dob);
        rowValues.put(EMAIL_COLUMN_NAME, email);
        rowValues.put(AVATAR_COLUMN_NAME, avatarId);
        return database.insertOrThrow("contact_details", null, rowValues);
    }

    // Hàm mới: Lấy danh sách Contact object thay vì String
    public List<Contact> getAllContacts() {
        List<Contact> contactList = new ArrayList<>();
        Cursor results = database.query("contact_details",
                new String[]{ID_COLUMN_NAME, NAME_COLUMN_NAME, DOB_COLUMN_NAME, EMAIL_COLUMN_NAME, AVATAR_COLUMN_NAME},
                null, null, null, null, NAME_COLUMN_NAME);

        results.moveToFirst();
        while (!results.isAfterLast()) {
            int id = results.getInt(0);
            String name = results.getString(1);
            String dob = results.getString(2);
            String email = results.getString(3);
            int avatar = results.getInt(4);

            contactList.add(new Contact(id, name, dob, email, avatar));
            results.moveToNext();
        }
        results.close();
        return contactList;
    }
}