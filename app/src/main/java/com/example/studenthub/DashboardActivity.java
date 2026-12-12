package com.example.studenthub;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

public class DashboardActivity extends BaseActivity {
    private CourseDb db;
    private CourseAdapter adapter;
    private DrawerLayout drawer;
    private TabLayout tabs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        db = new CourseDb(this);
        setupDrawer();
        setupTabs();
        setupList();
        setupCards();
    }

    private void setupDrawer() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        drawer = findViewById(R.id.drawer);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.menu_open, R.string.menu_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        ((NavigationView) findViewById(R.id.nav)).setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.navHome) showTab(0);
            else if (id == R.id.navCourses) showTab(1);
            else if (id == R.id.navProfile) open(ProfileActivity.class);
            else if (id == R.id.navLogout) openFresh(LoginActivity.class);
            drawer.closeDrawer(GravityCompat.START);
            return true;
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) drawer.closeDrawer(GravityCompat.START);
                else finish();
            }
        });
    }

    private void setupTabs() {
        tabs = findViewById(R.id.tabs);
        tabs.addTab(tabs.newTab().setText(R.string.home));
        tabs.addTab(tabs.newTab().setText(R.string.courses));
        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                boolean home = tab.getPosition() == 0;
                findViewById(R.id.tabHome).setVisibility(home ? View.VISIBLE : View.GONE);
                findViewById(R.id.listCourses).setVisibility(home ? View.GONE : View.VISIBLE);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) { }

            @Override
            public void onTabReselected(TabLayout.Tab tab) { }
        });
    }

    private void showTab(int position) { tabs.selectTab(tabs.getTabAt(position)); }

    private void setupList() {
        ListView list = findViewById(R.id.listCourses);
        adapter = new CourseAdapter(this, this::showPopup);
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> showDetails(adapter.getItem(position)));
        registerForContextMenu(list);
        refresh();
    }

    private void refresh() {
        adapter.clear();
        adapter.addAll(db.getAll());
    }

    private void setupCards() {
        findViewById(R.id.cardCourses).setOnClickListener(v -> showTab(1));
        findViewById(R.id.cardProfile).setOnClickListener(v -> open(ProfileActivity.class));
        int[] cards = {R.id.cardAttendance, R.id.cardResults};
        int[] names = {R.string.attendance, R.string.results};
        for (int i = 0; i < cards.length; i++) {
            String message = getString(names[i]) + " " + getString(R.string.soon);
            findViewById(cards[i]).setOnClickListener(v ->
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show());
        }
    }

    // Options menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.optAdd) editCourse(null);
        else if (id == R.id.optAbout) toast(R.string.about_text);
        else if (id == R.id.optLogout) openFresh(LoginActivity.class);
        else return super.onOptionsItemSelected(item);
        return true;
    }

    // Context menu (long press on a course)
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, v, info);
        getMenuInflater().inflate(R.menu.context, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Course course = adapter.getItem(info.position);
        if (item.getItemId() == R.id.ctxEdit) {
            editCourse(course);
        } else {
            new AlertDialog.Builder(this)
                    .setMessage(R.string.delete_q)
                    .setPositiveButton(R.string.delete, (d, w) -> {
                        db.delete(course.id);
                        refresh();
                    })
                    .setNegativeButton(R.string.cancel, null)
                    .show();
        }
        return true;
    }

    // Popup menu (three-dot button on a course)
    private void showPopup(View anchor, Course course) {
        PopupMenu popup = new PopupMenu(this, anchor);
        popup.inflate(R.menu.popup);
        popup.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.popDetails) {
                showDetails(course);
            } else {
                Intent send = new Intent(Intent.ACTION_SEND).setType("text/plain")
                        .putExtra(Intent.EXTRA_TEXT, course.title + " - " + course.teacher);
                startActivity(Intent.createChooser(send, getString(R.string.share)));
            }
            return true;
        });
        popup.show();
    }

    private void showDetails(Course course) {
        new AlertDialog.Builder(this).setTitle(course.title).setMessage(course.teacher).show();
    }

    private EditText input(int hint, String value) {
        EditText field = new EditText(this);
        field.setHint(hint);
        field.setSingleLine();
        field.setText(value);
        return field;
    }

    private void editCourse(Course course) {
        EditText title = input(R.string.course_title, course == null ? "" : course.title);
        EditText teacher = input(R.string.teacher, course == null ? "" : course.teacher);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(48, 16, 48, 0);
        box.addView(title);
        box.addView(teacher);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(course == null ? R.string.add_course : R.string.edit_course)
                .setView(box)
                .setPositiveButton(R.string.save, null)
                .setNegativeButton(R.string.cancel, null)
                .show();

        // Set after show() so the dialog stays open when validation fails
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = title.getText().toString().trim();
            String person = teacher.getText().toString().trim();
            if (name.isEmpty()) title.setError(getString(R.string.required));
            else if (person.isEmpty()) teacher.setError(getString(R.string.required));
            else {
                db.save(course == null ? 0 : course.id, name, person);
                refresh();
                showTab(1);
                dialog.dismiss();
            }
        });
    }
}
