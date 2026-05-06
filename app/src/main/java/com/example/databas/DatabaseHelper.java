package com.example.databas;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public DatabaseHelper(Context context) {
        super(context, "Sekolah.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE siswa (NIS TEXT PRIMARY KEY, NAMA TEXT, NILAI INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS siswa");
        onCreate(db);
    }

    public boolean insertData(String nis, String nama, int nilai) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("NIS", nis); cv.put("NAMA", nama); cv.put("NILAI", nilai);
        return db.insert("siswa", null, cv) != -1;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = this.getReadableDatabase();
        // Penting: SimpleCursorAdapter butuh kolom _id
        return db.rawQuery("SELECT NIS as _id, NIS, NAMA, NILAI FROM siswa", null);
    }

    public Cursor getOneData(String nis) {
        return this.getReadableDatabase().rawQuery("SELECT * FROM siswa WHERE NIS = ?", new String[]{nis});
    }

    public boolean updateData(String nis, String nama, int nilai) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("NAMA", nama); cv.put("NILAI", nilai);
        return db.update("siswa", cv, "NIS = ?", new String[]{nis}) > 0;
    }

    public Integer deleteData(String nis) {
        return this.getWritableDatabase().delete("siswa", "NIS = ?", new String[]{nis});
    }
}