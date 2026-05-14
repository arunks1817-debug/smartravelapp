package com.example.smarttravelapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    Button payNowBtn;

    String passengerName = "";
    String selectedSeat = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        payNowBtn = findViewById(R.id.payNowBtn);

        passengerName = getIntent().getStringExtra("name");
        selectedSeat = getIntent().getStringExtra("seat");

        payNowBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    PaymentActivity.this,
                    TicketActivity.class
            );

            intent.putExtra("name", passengerName);
            intent.putExtra("seat", selectedSeat);

            startActivity(intent);

        });
    }
}