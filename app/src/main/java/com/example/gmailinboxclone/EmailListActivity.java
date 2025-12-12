package com.example.gmailinboxclone;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class EmailListActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private TextView emailSender;
    private TextView emailSubject;
    private ListView simpleListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email_list);

        // Initialize views
        toolbar = findViewById(R.id.toolbar);
        emailSender = findViewById(R.id.emailSender);
        emailSubject = findViewById(R.id.emailSubject);
        simpleListView = findViewById(R.id.simpleListView);

        // Setup toolbar
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Email Details");
        }

        // Get data from intent
        String sender = getIntent().getStringExtra("sender");
        String subject = getIntent().getStringExtra("subject");

        if (sender != null) emailSender.setText(sender);
        if (subject != null) emailSubject.setText(subject);

        // Setup SimpleListView with sample data
        setupListView();
    }

    private void setupListView() {
        // Create sample data for the list
        String[] relatedEmails = {
                "Previous conversation - 2 days ago",
                "Initial inquiry - 1 week ago",
                "Follow up discussion - 3 days ago",
                "Meeting notes - 5 days ago",
                "Project update - 1 week ago",
                "Attachment shared - 4 days ago",
                "Response received - 6 days ago",
                "Important notification - 2 weeks ago",
                "Team collaboration - 1 week ago",
                "Final review - 3 days ago"
        };

        // Create adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                relatedEmails
        );

        // Set adapter
        simpleListView.setAdapter(adapter);

        // Set click listener
        simpleListView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedItem = relatedEmails[position];
            Toast.makeText(EmailListActivity.this,
                    "Selected: " + selectedItem, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle back button click
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}