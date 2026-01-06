

package com.example.madproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "mad_project.db";
    private static final int DB_VERSION = 2;

    private static final String TABLE_SUBJECT = "subject";
    private static final String TABLE_PAPER = "papers";

    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";

    private static final String COL_PAPER_ID = "id";
    private static final String COL_PAPER_SUBJECT = "subject";
    private static final String COL_PAPER_YEAR = "year";
    private static final String COL_PAPER_NAME = "paperName";
    private static final String COL_PAPER_FILE = "filePath";
    private static final String COL_PAPER_FINAL = "isFinal";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createSubjectTable = "CREATE TABLE " + TABLE_SUBJECT + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT UNIQUE)";
        db.execSQL(createSubjectTable);

        String createPaperTable = "CREATE TABLE " + TABLE_PAPER + "("
                + COL_PAPER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_PAPER_SUBJECT + " TEXT, "
                + COL_PAPER_YEAR + " TEXT, "
                + COL_PAPER_NAME + " TEXT, "
                + COL_PAPER_FILE + " TEXT, "
                + COL_PAPER_FINAL + " INTEGER DEFAULT 0)";
        db.execSQL(createPaperTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUBJECT);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PAPER);
        onCreate(db);
    }

    // ================= SUBJECT =================
    public boolean insertSubject(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, name);
        long res = db.insert(TABLE_SUBJECT, null, cv);
        db.close();
        return res != -1;
    }

    public boolean deleteSubject(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_SUBJECT, COL_NAME + "=?", new String[]{name});
        db.close();
        return rows > 0;
    }

    public void updateSubject(String oldName, String newName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, newName);
        db.update(TABLE_SUBJECT, cv, COL_NAME + "=?", new String[]{oldName});
        db.close();
    }

    public ArrayList<String> getAllSubjects() {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_SUBJECT, new String[]{COL_NAME}, null,
                null, null, null, COL_NAME + " ASC");
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    list.add(cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        db.close();
        return list;
    }

    public boolean isTableEmpty(String tableName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + tableName, null);
        boolean empty = true;
        if (cursor != null) {
            if (cursor.moveToFirst()) empty = cursor.getInt(0) == 0;
            cursor.close();
        }
        db.close();
        return empty;
    }

    // ================= GET YEARS FOR SUBJECT =================
    public ArrayList<String> getYearsForSubject(String subject) {
        ArrayList<String> years = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT DISTINCT " + COL_PAPER_YEAR + " FROM " + TABLE_PAPER +
                        " WHERE " + COL_PAPER_SUBJECT + "=? ORDER BY " + COL_PAPER_YEAR + " ASC",
                new String[]{subject});
                Log.d("DEBUG_DB", "Years for subject " + subject + ": " + years.toString());



        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    years.add(cursor.getString(cursor.getColumnIndexOrThrow(COL_PAPER_YEAR)));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }

        return years;
    }

    // ================= PAPERS =================

    // 1️⃣ Insert a paper
    public boolean insertPaper(String subject, String year, String paperName, String filePath, boolean isFinal) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PAPER_SUBJECT, subject);
        cv.put(COL_PAPER_YEAR, year);
        cv.put(COL_PAPER_NAME, paperName);
        cv.put(COL_PAPER_FILE, filePath);
        cv.put(COL_PAPER_FINAL, isFinal ? 1 : 0);
        long res = db.insert(TABLE_PAPER, null, cv);
        db.close();
        return res != -1;
    }

    // 2️⃣ Update a paper
    public boolean updatePaper(int id, String subject, String year, String paperName, String filePath, boolean isFinal) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PAPER_SUBJECT, subject);
        cv.put(COL_PAPER_YEAR, year);
        cv.put(COL_PAPER_NAME, paperName);
        cv.put(COL_PAPER_FILE, filePath);
        cv.put(COL_PAPER_FINAL, isFinal ? 1 : 0);
        int rows = db.update(TABLE_PAPER, cv, COL_PAPER_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }


    // Only update filePath for a given paper ID
    public boolean updatePaperFile(int id, String filePath) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PAPER_FILE, filePath);
        int rows = db.update(TABLE_PAPER, cv, COL_PAPER_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }


    // 3️⃣ Delete a paper by ID
    public boolean deletePaper(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_PAPER, COL_PAPER_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    // 4️⃣ Get papers for a subject and year
    public ArrayList<Paper> getPapers(String subject, String year) {
        ArrayList<Paper> papers = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PAPER,
                new String[]{COL_PAPER_ID, COL_PAPER_SUBJECT, COL_PAPER_YEAR, COL_PAPER_NAME, COL_PAPER_FILE, COL_PAPER_FINAL},
                COL_PAPER_SUBJECT + "=? AND " + COL_PAPER_YEAR + "=?",
                new String[]{subject, year}, null, null, COL_PAPER_NAME + " ASC");

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PAPER_ID));
                    String sub = cursor.getString(cursor.getColumnIndexOrThrow(COL_PAPER_SUBJECT));
                    String yr = cursor.getString(cursor.getColumnIndexOrThrow(COL_PAPER_YEAR));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_PAPER_NAME));
                    String file = cursor.getString(cursor.getColumnIndexOrThrow(COL_PAPER_FILE));
                    boolean finalPaper = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PAPER_FINAL)) == 1;
                    papers.add(new Paper(id, sub, yr, name, file, finalPaper));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        db.close();
        return papers;
    }


}

