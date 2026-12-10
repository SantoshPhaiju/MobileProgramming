package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.btnClick);
        TextView message = findViewById(R.id.txtMessage);

        button.setOnClickListener(v -> {
            message.setText("Button clicked!");
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("login Activity", "Hello destroyed");
    }
}