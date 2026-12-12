package com.example.studenthub;

import android.widget.TextView;
import android.os.Bundle;

public class ProfileActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        ((TextView) findViewById(R.id.tvName)).setText(savedName());
        ((TextView) findViewById(R.id.tvEmail)).setText(savedEmail());
        findViewById(R.id.btnLogout).setOnClickListener(v -> openFresh(LoginActivity.class));
    }
}
