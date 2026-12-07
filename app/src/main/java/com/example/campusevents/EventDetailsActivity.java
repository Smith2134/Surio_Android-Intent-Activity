package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Receiver screen. Displays the extras sent by MainActivity and hands the venue
 * to a map app with an implicit Intent.
 */
public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent detailsIntent = getIntent();
        String title = detailsIntent.getStringExtra(IntentKeys.TITLE);
        int seats = detailsIntent.getIntExtra(IntentKeys.SEATS, -1);
        String venue = detailsIntent.getStringExtra(IntentKeys.VENUE);
        boolean hasVenue = venue != null && !venue.trim().isEmpty();

        TextView eventTitle = findViewById(R.id.eventTitle);
        TextView seatCount = findViewById(R.id.seatCount);
        TextView venueText = findViewById(R.id.venueText);
        eventTitle.setText(title == null || title.trim().isEmpty() ? "Untitled event" : title);
        seatCount.setText(seats < 0 ? "Seats unavailable" : "Seats: " + seats);
        venueText.setText(hasVenue ? venue : "Venue unavailable");

        Button openMap = findViewById(R.id.openMap);
        openMap.setEnabled(hasVenue);
        openMap.setOnClickListener(v -> {
            Uri location = Uri.parse("geo:0,0?q=" + Uri.encode(venue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No map app available.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
