package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        TextView txtwelcome = findViewById(R.id.txtwelcome);
        RadioGroup rgItems = findViewById(R.id.rgItems);
        Button btnvieworder = findViewById(R.id.btnvieworder);
        Button Logoutbtn = findViewById(R.id.Logoutbtn);

        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtwelcome.setText("Welcome, " + username + "!");

        btnvieworder.setOnClickListener(view -> {
            int selectedId = rgItems.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(DashboardActivity.this, "Please select an item first!", Toast.LENGTH_SHORT).show();
                return;
            }

            String productName;
            String productPrice;
            int productImage;

            if (selectedId == R.id.rbAcrylicPainting) {
                productName = "Acrylic Painting Set";
                productPrice = "₱370";
                productImage = R.drawable.ayrlic_painting_set;
            } else if (selectedId == R.id.rbCanvas) {
                productName = "Canvas";
                productPrice = "₱500";
                productImage = R.drawable.canvas;
            } else {
                productName = "Polymer Clay";
                productPrice = "₱385";
                productImage = R.drawable.polymer_clay;
            }

            Intent intent = new Intent(DashboardActivity.this, OrderSummary.class);
            intent.putExtra("productName", productName);
            intent.putExtra("productPrice", productPrice);
            intent.putExtra("productImage", productImage);
            startActivity(intent);
        });
        Logoutbtn.setOnClickListener(view -> {
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }
}
