package com.example.studenthub;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/** SQLite data source for courses. */
public class CourseDb extends SQLiteOpenHelper {
    CourseDb(Context context) { super(context, "hub.db", null, 1); }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE courses (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, teacher TEXT)");
        String[][] sample = {{"Mobile App Development", "Teacher A"},
                {"Database Systems", "Teacher B"}, {"Software Engineering", "Teacher C"}};
        for (String[] s : sample) {
            db.insert("courses", null, values(s[0], s[1]));
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { }

    private ContentValues values(String title, String teacher) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("teacher", teacher);
        return v;
    }

    List<Course> getAll() {
        List<Course> list = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery("SELECT id, title, teacher FROM courses", null)) {
            while (c.moveToNext()) {
                list.add(new Course(c.getLong(0), c.getString(1), c.getString(2)));
            }
        }
        return list;
    }

    /** Inserts when id is 0, otherwise updates. */
    void save(long id, String title, String teacher) {
        if (id == 0) getWritableDatabase().insert("courses", null, values(title, teacher));
        else getWritableDatabase().update("courses", values(title, teacher), "id=?", new String[]{String.valueOf(id)});
    }

    void delete(long id) {
        getWritableDatabase().delete("courses", "id=?", new String[]{String.valueOf(id)});
    }
}
