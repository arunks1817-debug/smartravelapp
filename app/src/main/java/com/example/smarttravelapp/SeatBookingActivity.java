package com.example.smarttravelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SeatBookingActivity extends AppCompatActivity {

    Button A1, A2, A3, A4, B1, B2, B3, B4;
    Button confirmBookingBtn;

    String selectedSeat = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seat_booking);

        A1 = findViewById(R.id.A1);
        A2 = findViewById(R.id.A2);
        A3 = findViewById(R.id.A3);
        A4 = findViewById(R.id.A4);

        B1 = findViewById(R.id.B1);
        B2 = findViewById(R.id.B2);
        B3 = findViewById(R.id.B3);
        B4 = findViewById(R.id.B4);

        confirmBookingBtn = findViewById(R.id.confirmBookingBtn);

        setSeatClick(A1);
        setSeatClick(A2);
        setSeatClick(A3);
        setSeatClick(A4);

        setSeatClick(B1);
        setSeatClick(B2);
        setSeatClick(B3);
        setSeatClick(B4);

        confirmBookingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(selectedSeat.isEmpty()) {

                    Toast.makeText(
                            SeatBookingActivity.this,
                            "Please select seat",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    Intent intent = new Intent(
                            SeatBookingActivity.this,
                            PassengerActivity.class
                    );

                    intent.putExtra("seat", selectedSeat);

                    startActivity(intent);
                }
            }
        });
    }

    private void setSeatClick(Button seatBtn) {

        seatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                selectedSeat = seatBtn.getText().toString();

                seatBtn.setBackgroundTintList(
                        getColorStateList(android.R.color.holo_red_dark)
                );

                Toast.makeText(
                        SeatBookingActivity.this,
                        "Selected Seat: " + selectedSeat,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}