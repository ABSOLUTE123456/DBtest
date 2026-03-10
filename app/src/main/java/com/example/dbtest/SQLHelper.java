package com.example.dbtest;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SQLHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "DataBaseSmpl.db";
    private static final int DATABASE_VERSION = 4;

    public static final String TABLE_NAME = "table1";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_AGE = "age";
    public static final String COLUMN_CAR = "car"; // Новая колонка

    private static final String SQL_CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NAME + " TEXT NOT NULL, " +
                    COLUMN_AGE + " INTEGER NOT NULL, " +
                    COLUMN_CAR + " TEXT);"; // Добавляем колонку для машины

    public SQLHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE);
        insertInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    private void insertInitialData(SQLiteDatabase db) {
        String[] cars = {
                "Киа Рио",
                "Хендай Солярис",
                "Шкода Октавиа",
                "Киа К5",
                "Мерседес Майбах",
                "БМВ М5 Лардж",
                "Лада Ларгус",
                "Рено Логан",
                "Хендай Элантра"
        };

        ContentValues values1 = new ContentValues();
        values1.put(COLUMN_NAME, "Фарход");
        values1.put(COLUMN_AGE, 14);
        values1.put(COLUMN_CAR, cars[0]);
        db.insert(TABLE_NAME, null, values1);

        ContentValues values2 = new ContentValues();
        values2.put(COLUMN_NAME, "Рафик");
        values2.put(COLUMN_AGE, 14);
        values2.put(COLUMN_CAR, cars[1]);
        db.insert(TABLE_NAME, null, values2);

        ContentValues values3 = new ContentValues();
        values3.put(COLUMN_NAME, "Бурмалдак");
        values3.put(COLUMN_AGE, 36);
        values3.put(COLUMN_CAR, cars[2]);
        db.insert(TABLE_NAME, null, values3);

        ContentValues values4 = new ContentValues();
        values4.put(COLUMN_NAME, "Улугбек");
        values4.put(COLUMN_AGE, 5);
        values4.put(COLUMN_CAR, cars[3]);
        db.insert(TABLE_NAME, null, values4);

        ContentValues values5 = new ContentValues();
        values5.put(COLUMN_NAME, "Дилшот");
        values5.put(COLUMN_AGE, 11);
        values5.put(COLUMN_CAR, cars[4]);
        db.insert(TABLE_NAME, null, values5);

        ContentValues values6 = new ContentValues();
        values6.put(COLUMN_NAME, "Бахтияр");
        values6.put(COLUMN_AGE, 13);
        values6.put(COLUMN_CAR, cars[5]);
        db.insert(TABLE_NAME, null, values6);

        ContentValues values7 = new ContentValues();
        values7.put(COLUMN_NAME, "Азамат");
        values7.put(COLUMN_AGE, 7);
        values7.put(COLUMN_CAR, cars[6]);
        db.insert(TABLE_NAME, null, values7);

        ContentValues values8 = new ContentValues();
        values8.put(COLUMN_NAME, "Алишер");
        values8.put(COLUMN_AGE, 8);
        values8.put(COLUMN_CAR, cars[7]);
        db.insert(TABLE_NAME, null, values8);

        ContentValues values9 = new ContentValues();
        values9.put(COLUMN_NAME, "Азар");
        values9.put(COLUMN_AGE, 8);
        values9.put(COLUMN_CAR, cars[8]);
        db.insert(TABLE_NAME, null, values9);
    }

    public Cursor getAllDataFromTable1() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_NAME, null, null, null, null, null, null);
    }

    public Cursor searchByName(String searchText) {
        SQLiteDatabase db = this.getReadableDatabase();

        String selection = COLUMN_NAME + " LIKE ? OR " + COLUMN_CAR + " LIKE ?";
        String[] selectionArgs = new String[]{"%" + searchText + "%", "%" + searchText + "%"};

        return db.query(
                TABLE_NAME,
                null,
                selection,
                selectionArgs,
                null,
                null,
                COLUMN_NAME + " ASC"
        );
    }

    public long addToTable1(String name, int age, String car) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_AGE, age);
        values.put(COLUMN_CAR, car);
        return db.insert(TABLE_NAME, null, values);
    }
}