package com.example.demo;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class SplashActivity extends AppCompatActivity {

    private static final String TAG = "Welcome to SplashActivity";
    private static final long SPLASH_DELAY = 10000;

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable jumpToMain = new Runnable(){
        @Override
        public void run() {
            if (!isFinishing()) {
                Intent intent = new Intent(SplashActivity.this,AppMainActivity.class);
                startActivity(intent);
                finish();  // 关闭 Splash 页面，防止返回键回到它
            }
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate:Activity is being created.");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);


        //
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //延迟两秒之后开始跳转
        handler.postDelayed(jumpToMain, SPLASH_DELAY);
    }

    @Override
    protected void onDestroy(){
        super.onDestroy();

        handler.removeCallbacks(jumpToMain);
    }


}