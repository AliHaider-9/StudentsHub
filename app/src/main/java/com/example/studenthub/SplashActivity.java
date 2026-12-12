package com.example.studenthub;

import android.os.Handler;
import android.os.Looper;
import android.os.Bundle;

public class SplashActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(() -> {
            if (!isFinishing()) {
                open(LoginActivity.class);
                finish();
            }
        }, 2000);
    }
}
