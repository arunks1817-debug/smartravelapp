package com.example.smarttravelapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TicketActivity extends AppCompatActivity {

    TextView passengerNameText, seatNumberText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket);

        passengerNameText = findViewById(R.id.passengerNameText);
        seatNumberText = findViewById(R.id.seatNumberText);

        String passengerName = getIntent().getStringExtra("name");
        String seatNumber = getIntent().getStringExtra("seat");

        passengerNameText.setText("Passenger Name: " + passengerName);
        seatNumberText.setText("Seat Number: " + seatNumber);
    }
}