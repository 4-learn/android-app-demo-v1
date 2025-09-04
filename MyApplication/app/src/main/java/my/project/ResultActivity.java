package my.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {
    private double result_BMI = -1.0D;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.result_activity);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            // 身高/體重 → 計算 BMI
            double height = Double.parseDouble(bundle.getString("KEY_HEIGHT")) / 100.0;
            double weight = Double.parseDouble(bundle.getString("KEY_WEIGHT"));
            double BMI = weight / (height * height);
            result_BMI = BMI;
            ((TextView) findViewById(R.id.result)).setText(String.valueOf(BMI));
        }

        // 使用 OnBackPressedDispatcher 攔截返回手勢/按鍵
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent data = new Intent();
                data.putExtra("BMI", String.valueOf(result_BMI));
                setResult(RESULT_OK, data);
                finish(); // 關閉 Activity
            }
        });
    }
}
