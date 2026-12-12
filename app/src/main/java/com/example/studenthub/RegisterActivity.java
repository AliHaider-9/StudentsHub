package com.example.studenthub;

import android.os.Bundle;

public class RegisterActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            if (!required(R.id.etName) || !validEmail(R.id.etEmail)
                    || !validPasswords(R.id.etPass, R.id.etConfirm)) return;
            prefs().edit()
                    .putString("name", text(R.id.etName))
                    .putString("email", text(R.id.etEmail))
                    .putString("password", text(R.id.etPass))
                    .apply();
            toast(R.string.registered);
            finish();
        });
    }
}
