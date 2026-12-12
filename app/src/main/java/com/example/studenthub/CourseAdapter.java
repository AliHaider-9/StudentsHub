package com.example.studenthub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.function.BiConsumer;

/** Custom adapter that binds a Course to row_course.xml. */
public class CourseAdapter extends ArrayAdapter<Course> {
    private final BiConsumer<View, Course> onMore;

    CourseAdapter(Context context, BiConsumer<View, Course> onMore) {
        super(context, R.layout.row_course);
        this.onMore = onMore;
    }

    @Override
    public View getView(int position, View row, ViewGroup parent) {
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.row_course, parent, false);
        }
        Course course = getItem(position);
        ((TextView) row.findViewById(R.id.tvTitle)).setText(course.title);
        ((TextView) row.findViewById(R.id.tvTeacher)).setText(course.teacher);
        row.findViewById(R.id.btnMore).setOnClickListener(v -> onMore.accept(v, course));
        return row;
    }
}
