package com.example.smarttravelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BusListActivity extends AppCompatActivity {

    LinearLayout busContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bus_list);

        busContainer = findViewById(R.id.busContainer);

        String from = getIntent().getStringExtra("from");
        String to = getIntent().getStringExtra("to");

        if (to.equalsIgnoreCase("Goa")) {

            addBus("VRL Travels", "9:00 PM", "₹1200");
            addBus("Sugama Travels", "10:00 PM", "₹1100");
            addBus("Orange Travels", "11:00 PM", "₹1300");

        } else if (to.equalsIgnoreCase("Chennai")) {

            addBus("SRS Travels", "8:00 PM", "₹900");
            addBus("KPN Travels", "9:30 PM", "₹950");
            addBus("Parveen Travels", "10:30 PM", "₹1000");

        } else {

            TextView noBus = new TextView(this);
            noBus.setText("No buses available");
            noBus.setTextSize(22);
            busContainer.addView(noBus);
        }
    }

    private void addBus(String busName, String time, String price) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(30,30,30,30);

        TextView name = new TextView(this);
        name.setText(busName);
        name.setTextSize(24);

        TextView departure = new TextView(this);
        departure.setText("Departure: " + time);

        TextView rate = new TextView(this);
        rate.setText("Price: " + price);

        Button bookBtn = new Button(this);
        bookBtn.setText("Book Seat");

        bookBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        BusListActivity.this,
                        SeatBookingActivity.class
                );

                startActivity(intent);
            }
        });

        card.addView(name);
        card.addView(departure);
        card.addView(rate);
        card.addView(bookBtn);

        busContainer.addView(card);
    }
}