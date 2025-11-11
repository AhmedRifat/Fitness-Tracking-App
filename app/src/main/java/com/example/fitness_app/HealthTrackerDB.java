package com.example.fitness_app;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class HealthTrackerDB extends SQLiteOpenHelper {

    public HealthTrackerDB(Context context) {
        super(context, "HealthTrackerDB.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        System.out.println("DB@OnCreate");

        String sql = "CREATE TABLE health_logs ("
                + "log_id TEXT PRIMARY KEY,"
                + "user_id TEXT,"
                + "date TEXT,"
                + "step_count INTEGER,"
                + "calories_burned REAL,"
                + "water_intake REAL,"
                + "sleep_duration REAL,"
                + "height REAL,"
                + "weight REAL,"
                + "age INTEGER"
                + ")";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        System.out.println("Upgrade database if needed");
        // Example: db.execSQL("ALTER TABLE health_logs ADD COLUMN new_column TEXT");
    }

    /**
     * Insert or update a health log for a specific user and date.
     */
    public void insertHealthLog(String userId, String date,
                                int stepCount, double caloriesBurned,
                                double waterIntake, double sleepDuration,
                                double height, double weight, int age) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        String logId = userId + "_" + date;

        values.put("log_id", logId);
        values.put("user_id", userId);
        values.put("date", date);
        values.put("step_count", stepCount);
        values.put("calories_burned", caloriesBurned);
        values.put("water_intake", waterIntake);
        values.put("sleep_duration", sleepDuration);
        values.put("height", height);
        values.put("weight", weight);
        values.put("age", age);

        db.insertWithOnConflict("health_logs", null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    /**
     * Delete a specific health log (by userId and date).
     */
    public void deleteHealthLog(String userId, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        String logId = userId + "_" + date;
        db.delete("health_logs", "log_id=?", new String[]{logId});
        db.close();
    }

    /**
     * Select all health logs for a user between two dates (e.g., for graph).
     */
    public Cursor getLogsBetweenDates(String userId, String startDate, String endDate) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM health_logs WHERE user_id = ? AND date BETWEEN ? AND ? ORDER BY date ASC";
        return db.rawQuery(query, new String[]{userId, startDate, endDate});
    }

    /**
     * Select logs for a specific day.
     */
    public Cursor getLogByDate(String userId, String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM health_logs WHERE user_id = ? AND date = ?";
        return db.rawQuery(query, new String[]{userId, date});
    }

    /**
     * Select all logs in a specific month (format: 'YYYY-MM').
     */
    public Cursor getMonthlyLogs(String userId, String monthYear) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM health_logs WHERE user_id = ? AND date LIKE ? ORDER BY date ASC";
        return db.rawQuery(query, new String[]{userId, monthYear + "%"});
    }

    public Cursor getData(String query) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res=null;
        try {
            res = db.rawQuery(query, null);
        } catch (Exception e){
            e.printStackTrace();
        }
        return res;
    }
}