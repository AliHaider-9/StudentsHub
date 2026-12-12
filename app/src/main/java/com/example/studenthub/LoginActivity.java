package com.example.studenthub;

import android.os.Bundle;

public class LoginActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            if (!required(R.id.etUser) || !required(R.id.etPass)) return;
            String user = text(R.id.etUser);
            boolean known = user.equalsIgnoreCase(savedEmail()) || user.equalsIgnoreCase(savedName());
            if (known && text(R.id.etPass).equals(savedPassword())) openFresh(DashboardActivity.class);
            else toast(R.string.bad_login);
        });
        findViewById(R.id.btnRegister).setOnClickListener(v -> open(RegisterActivity.class));
        findViewById(R.id.btnForgot).setOnClickListener(v -> open(ForgotActivity.class));
    }
}
