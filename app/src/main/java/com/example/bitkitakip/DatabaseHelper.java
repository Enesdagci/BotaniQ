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
    private static final int DB_VERSIN = 3;
    public static final String TABLE = "plants";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "plant_name";
    public static final String COL_TYPE = "plant_type";
    public static final String COL_INTERVAL ="plant_watering";
    public static final String COL_LAST_WATER = "plant_last_watered"; // Tarih ama 1970 ten beri olan ms

    public DatabaseHelper(Context context){
        super(context, DB_NAME, null, DB_VERSIN);
    }

    // Creating Database
    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("Create TABLE " + TABLE + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT NOT NULL, " +
                COL_TYPE + " TEXT, " +
                COL_INTERVAL + " INTEGER NOT NULL, " +
                COL_LAST_WATER + " INTEGER) ");
    }

    @Override
    public  void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    // Inserting Data
    public long addPlant(String name, String type, String watering){
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TYPE, type);
        values.put(COL_INTERVAL, watering);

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
                String watering = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_INTERVAL));
                String last_water = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_LAST_WATER));
                lists.add(new String[]{id, name, type, watering, last_water});
            }
        }
        return lists;
    }
    public String[] getPlant(long id){
        SQLiteDatabase db = getReadableDatabase();
        try(Cursor cursor = db.query(TABLE, null,
                COL_ID + " = ?", new String[]{String.valueOf(id)},
                null,null,null)){
            if (cursor.moveToFirst()){
                String idText = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_ID));
                String name = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_NAME));
                String type = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_TYPE));
                String watering = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_INTERVAL));
                String last_water = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_LAST_WATER));
                return new String[]{idText,name,type,watering,last_water};
            }
        }
        return null;
    }
    // Updating Data
    public  int updatePlant(long id, String name, String type, String watering){
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TYPE, type);
        values.put(COL_INTERVAL, watering);

        return  getWritableDatabase().update(TABLE, values, COL_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    public int lastWaterPlant(long id){
        ContentValues values = new ContentValues();
        values.put(COL_LAST_WATER, System.currentTimeMillis());

        return getWritableDatabase().update(TABLE, values,COL_ID + " =?",
                new String[]{String.valueOf(id)});
    }
    // Deleting Data
    public int deletePlant(long id){
        return getWritableDatabase().delete(TABLE, COL_ID + " = ?",
        new String[]{String.valueOf(id)});
    }

}
