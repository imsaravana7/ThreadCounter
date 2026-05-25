package com.example.threadcounter;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView txtCounter;
    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtCounter = findViewById(R.id.txtCounter);
        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(v -> {

            new Thread(() -> {

                for (int i = 1; i <= 10; i++) {
                    int count = i;

                    runOnUiThread(() -> txtCounter.setText("Count: " + count));

                    try {
                        Thread.sleep(1000); // 1 second delay
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

            }).start();

        });
    }
}
