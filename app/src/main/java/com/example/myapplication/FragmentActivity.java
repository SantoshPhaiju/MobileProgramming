
package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class FragmentActivity extends AppCompatActivity {

    Button firstButton, secondButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fragment);

        firstButton = findViewById(R.id.button1);
        secondButton = findViewById(R.id.button2);

        // Display FirstFragment
        firstButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new FirstFragment();

                FragmentManager manager =
                        getSupportFragmentManager();

                FragmentTransaction transaction =
                        manager.beginTransaction();

                transaction.replace(R.id.fragment_first, fragment);

                transaction.commit();
            }
        });

        // Display SecondFragment
        secondButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new SecondFragment();

                FragmentManager manager =
                        getSupportFragmentManager();

                FragmentTransaction transaction =
                        manager.beginTransaction();

                transaction.replace(R.id.fragment_first, fragment);

                transaction.commit();
            }
        });
    }
}
