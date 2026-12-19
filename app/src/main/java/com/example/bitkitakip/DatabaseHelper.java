package com.example.bitkitakip;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "plants.db";
    private static final int DB_VERSIN = 1;
    public static final String TABLE = "plants";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "plant_name";
    public static final String COL_TYPE = "plant_type";

    public DatabaseHelper(Context context){
        super(context, DB_NAME, null, DB_VERSIN);
    }

    // Creating Database
    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("Create TABLE " + TABLE + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT NOT NULL, " +
                COL_TYPE + " TEXT)");
    }

    @Override
    public  void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    // Inserting Data
    public long addPlant(String name, String type){
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TYPE, type);

        long newId = db.insert(TABLE,null, values);
        return newId;
    }

    // Reading Data
    public List<String[]> allPlants(){
        List<String[]> lists = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.query(TABLE, null, null, null,
                null,null, COL_NAME + " ASC")){
            while (cursor.moveToNext()){
                String id = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_ID));
                String name = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_NAME));
                String type = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_TYPE));
                lists.add(new String[]{id, name, type});
            }
        }
        return lists;
    }
    // Updating Data
    public  int updatePlant(long id, String name, String type){
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TYPE, type);

        return  getWritableDatabase().update(TABLE, values, COL_ID + " = ?",
                new String[]{String.valueOf(id)});
    }
    // Deleting Data
    public int deletePlant(long id){
        return getWritableDatabase().delete(TABLE, COL_ID + " = ?",
        new String[]{String.valueOf(id)});
    }

}
