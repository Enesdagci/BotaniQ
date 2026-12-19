package com.example.bitkitakip;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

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

    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("Create TABLE " + TABLE + "(" +
                COL_ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + "TEXT NOT NULL, " +
                COL_TYPE + "TEXT)");
    }

    @Override
    public  void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

}
