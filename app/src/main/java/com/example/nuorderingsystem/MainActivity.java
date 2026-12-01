package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        EditText Usernameedt = findViewById(R.id.Usernameedt);
        EditText Passwordedt = findViewById(R.id.Passwordedt);
        Button Loginbtn = findViewById(R.id.Loginbtn);

        Loginbtn.setOnClickListener(v -> {
            String username = Usernameedt.getText().toString().trim();
            String password = Passwordedt.getText().toString().trim();

            if (username.equals("student") && password.equals("12345")) {
                Toast.makeText(MainActivity.this, "Login Sucessful!",Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this,DashboardActivity.class);

                startActivity(intent);

            } else {
                Toast.makeText(MainActivity.this, "invalid username or password!", Toast.LENGTH_SHORT).show();
            }
        });

    }
}