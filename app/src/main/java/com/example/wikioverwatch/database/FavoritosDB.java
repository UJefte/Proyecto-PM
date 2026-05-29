package com.example.wikioverwatch.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class FavoritosDB extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "favoritos.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_FAVORITOS = "favoritos";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_HERO_ID = "hero_id";

    public FavoritosDB(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_FAVORITOS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_HERO_ID + " INTEGER UNIQUE" + ")";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORITOS);
        onCreate(db);
    }

    public void agregarFavorito(int heroId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_HERO_ID, heroId);
        db.insertWithOnConflict(TABLE_FAVORITOS, null, values, SQLiteDatabase.CONFLICT_IGNORE);
        db.close();
    }

    public void eliminarFavorito(int heroId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FAVORITOS, COLUMN_HERO_ID + "=?", new String[]{String.valueOf(heroId)});
        db.close();
    }

    public boolean esFavorito(int heroId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FAVORITOS, new String[]{COLUMN_HERO_ID},
                COLUMN_HERO_ID + "=?", new String[]{String.valueOf(heroId)},
                null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public List<Integer> obtenerFavoritos() {
        List<Integer> favoritos = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_HERO_ID + " FROM " + TABLE_FAVORITOS, null);
        if (cursor.moveToFirst()) {
            do {
                favoritos.add(cursor.getInt(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return favoritos;
    }
}
