package com.example.bmical;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        Toast.makeText(this, "onCreate() called. Instance: " + this.hashCode(), Toast.LENGTH_SHORT).show();

        // 用來再次啟動 ResultActivity 的按鈕 (這是你原本的舊程式碼)
        Button relaunchButton = findViewById(R.id.relaunch_button);
        relaunchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultActivity.this, ResultActivity.class);
                startActivity(intent);
            }
        });

        // 新增：用來啟動 MainActivity 的按鈕
        Button launchMainButton = findViewById(R.id.btn_launch_main);
        launchMainButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 啟動 MainActivity
                Intent intent = new Intent(ResultActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Toast.makeText(this, "onNewIntent() called.", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy() called. Instance: " + this.hashCode(), Toast.LENGTH_SHORT).show();
    }
}
