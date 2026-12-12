package com.example.studenthub;

import android.os.Bundle;

public class ResetActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset);
        findViewById(R.id.btnReset).setOnClickListener(v -> {
            if (!validPasswords(R.id.etPass, R.id.etConfirm)) return;
            prefs().edit().putString("password", text(R.id.etPass)).apply();
            toast(R.string.changed);
            openFresh(LoginActivity.class);
        });
    }
}
