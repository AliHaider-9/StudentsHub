package com.example.studenthub;

import android.os.Bundle;

public class ForgotActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot);
        findViewById(R.id.btnSend).setOnClickListener(v -> {
            if (!validEmail(R.id.etEmail)) return;
            if (!text(R.id.etEmail).equalsIgnoreCase(savedEmail())) {
                fail(R.id.etEmail, R.string.no_account);
                return;
            }
            toast(R.string.sent);
            open(ResetActivity.class);
        });
    }
}
