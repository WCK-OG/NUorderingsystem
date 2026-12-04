package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class OrderSummary extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_ordersummary);
        Button btnShareOrder = findViewById(R.id.btnShareOrder);
        ImageView imgProduct = findViewById(R.id.imgProduct);
        TextView tvProductName = findViewById(R.id.tvProductName);
        TextView tvProductPrice = findViewById(R.id.tvProductPrice);
        Button Logoutbtn = findViewById(R.id.Logoutbtn);

        String productName = getIntent().getStringExtra("productName");
        String productPrice = getIntent().getStringExtra("productPrice");
        int productImage = getIntent().getIntExtra("productImage", 0);

        if (productName != null) {
            tvProductName.setText(productName);
        }
        if (productPrice != null) {
            tvProductPrice.setText("Price: " + productPrice);
        }
        if (productImage != 0) {
            imgProduct.setImageResource(productImage);
        }
        btnShareOrder.setOnClickListener(v -> {
            String orderDetails = "NU Ordering System - Order Summary\n"
                    + "Product: " + (productName != null ? productName : "N/A") + "\n"
                    + "Price: " + (productPrice != null ? productPrice : "N/A");

            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, orderDetails);
            startActivity(Intent.createChooser(share, "Share Order"));
        });
        Logoutbtn.setOnClickListener(view -> {
            Intent intent = new Intent(OrderSummary.this, MainActivity.class);
            startActivity(intent);
        });
    }
}
