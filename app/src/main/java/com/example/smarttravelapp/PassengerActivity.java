package com.example.smarttravelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class PassengerActivity extends AppCompatActivity {

    EditText passengerName;
    Button proceedPaymentBtn;

    String selectedSeat = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_passenger);

        passengerName = findViewById(R.id.passengerName);
        proceedPaymentBtn = findViewById(R.id.proceedPaymentBtn);

        selectedSeat = getIntent().getStringExtra("seat");

        proceedPaymentBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = passengerName.getText().toString();

                Intent intent = new Intent(
                        PassengerActivity.this,
                        PaymentActivity.class
                );

                intent.putExtra("name", name);
                intent.putExtra("seat", selectedSeat);

                startActivity(intent);
            }
        });
    }
}