
package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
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

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.my_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.item1) {
            Toast.makeText(
                    FragmentActivity.this,
                    "Hey mister!",
                    Toast.LENGTH_SHORT
            ).show();

            Log.d("Menu", "Settings");

        } else if (id == R.id.item2) {

            Toast.makeText(
                    FragmentActivity.this,
                    "Hey mister 2!",
                    Toast.LENGTH_SHORT
            ).show();

            Log.d("Menu", "Theme");
        } else if (id == R.id.item3) {

            Toast.makeText(
                    FragmentActivity.this,
                    "Hey mister 3!",
                    Toast.LENGTH_SHORT
            ).show();

            Log.d("Menu", "item 3 hehehe");
        } else {
            Toast.makeText(
                    FragmentActivity.this,
                    "Hey mister 4!",
                    Toast.LENGTH_SHORT
            ).show();

            Log.d("Menu", "item 4 hehehe");
        }

        return super.onOptionsItemSelected(item);
    }
}
