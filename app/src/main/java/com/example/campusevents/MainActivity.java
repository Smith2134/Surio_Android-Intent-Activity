package com.example.campusevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Sender screen. Reads the event title and seat count, validates them,
 * and opens EventDetailsActivity with an explicit Intent.
 */
public class MainActivity extends AppCompatActivity {

    /** Fixed venue for this lab. */
    static final String VENUE_NAME = "National University Manila";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText eventInput = findViewById(R.id.eventInput);
        EditText seatInput = findViewById(R.id.seatInput);

        findViewById(R.id.openDetails).setOnClickListener(v -> {
            String title = eventInput.getText().toString().trim();
            if (title.isEmpty()) {
                eventInput.setError("Enter an event title");
                return;
            }

            int seats;
            try {
                seats = Integer.parseInt(seatInput.getText().toString().trim());
            } catch (NumberFormatException e) {
                seats = -1;
            }
            if (seats < 0) {
                seatInput.setError("Enter a whole number of 0 or more");
                return;
            }

            Intent detailsIntent = new Intent(this, EventDetailsActivity.class);
            detailsIntent.putExtra(IntentKeys.TITLE, title);
            detailsIntent.putExtra(IntentKeys.SEATS, seats);
            detailsIntent.putExtra(IntentKeys.VENUE, VENUE_NAME);
            startActivity(detailsIntent);
        });
    }
}
