package com.example.smarttravelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText fromLocation, toLocation, travelDate;
    Button searchBusButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fromLocation = findViewById(R.id.fromLocation);
        toLocation = findViewById(R.id.toLocation);
        travelDate = findViewById(R.id.travelDate);

        searchBusButton = findViewById(R.id.searchBusButton);

        searchBusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String from = fromLocation.getText().toString();
                String to = toLocation.getText().toString();

                Intent intent = new Intent(
                        MainActivity.this,
                        BusListActivity.class
                );

                intent.putExtra("from", from);
                intent.putExtra("to", to);

                startActivity(intent);
            }
        });
    }
}