package com.example.studenthub;

import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/** Shared storage, validation and navigation. Local storage only, for demo purposes. */
public class BaseActivity extends AppCompatActivity {
    protected SharedPreferences prefs() { return getSharedPreferences("user", MODE_PRIVATE); }
    protected String savedName() { return prefs().getString("name", "student"); }
    protected String savedEmail() { return prefs().getString("email", "student@example.com"); }
    protected String savedPassword() { return prefs().getString("password", "123456"); }

    protected String text(int id) { return ((EditText) findViewById(id)).getText().toString().trim(); }

    protected boolean fail(int id, int message) {
        EditText field = findViewById(id);
        field.setError(getString(message));
        field.requestFocus();
        return false;
    }

    protected boolean required(int id) { return !text(id).isEmpty() || fail(id, R.string.required); }

    protected boolean validEmail(int id) {
        return required(id) && (Patterns.EMAIL_ADDRESS.matcher(text(id)).matches() || fail(id, R.string.bad_email));
    }

    protected boolean validPasswords(int pass, int confirm) {
        if (!required(pass)) return false;
        if (text(pass).length() < 6) return fail(pass, R.string.short_pw);
        return text(pass).equals(text(confirm)) || fail(confirm, R.string.mismatch);
    }

    protected void toast(int message) { Toast.makeText(this, message, Toast.LENGTH_SHORT).show(); }

    protected void open(Class<?> screen) { startActivity(new Intent(this, screen)); }

    /** Opens a screen and clears the back stack (after login, logout or reset). */
    protected void openFresh(Class<?> screen) {
        Intent intent = new Intent(this, screen);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
