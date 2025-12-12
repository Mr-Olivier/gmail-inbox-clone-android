package com.example.gmailinboxclone;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements UniversalAdapter.OnEmailClickListener {

    private RecyclerView recyclerView;
    private UniversalAdapter adapter;
    private List<Object> items;
    private Toolbar toolbar;
    private TabLayout tabLayout;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initViews();

        // Setup toolbar
        setupToolbar();

        // Setup toolbar icons
        setupToolbarIcons();

        // Setup RecyclerView
        setupRecyclerView();

        // Setup listeners
        setupListeners();

        // Load all items
        loadAllItems();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        tabLayout = findViewById(R.id.tabLayout);
        recyclerView = findViewById(R.id.emailRecyclerView);
        bottomNavigationView = findViewById(R.id.bottomNavigation);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
    }

    private void setupToolbarIcons() {
        // Search icon click - Show search dialog
        findViewById(R.id.searchIcon).setOnClickListener(v -> showSearchDialog());

        // Edit icon click
        findViewById(R.id.editIcon).setOnClickListener(v ->
                Toast.makeText(this, "Edit mode", Toast.LENGTH_SHORT).show()
        );

        // More icon click
        findViewById(R.id.moreIcon).setOnClickListener(v ->
                Toast.makeText(this, "More options", Toast.LENGTH_SHORT).show()
        );

        // Profile icon click
        findViewById(R.id.profileIcon).setOnClickListener(v ->
                Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show()
        );
    }

    private void showSearchDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        // Inflate custom layout
        View dialogView = LayoutInflater.from(this).inflate(R.layout.layout_search, null);
        EditText searchInput = dialogView.findViewById(R.id.searchInput);

        builder.setView(dialogView);
        builder.setPositiveButton("Search", (dialog, which) -> {
            String query = searchInput.getText().toString();
            if (!query.isEmpty()) {
                Toast.makeText(this, "Searching for: " + query, Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);

        AlertDialog dialog = builder.create();
        dialog.show();

        // Auto-focus on search input
        searchInput.requestFocus();
    }

    private void setupRecyclerView() {
        items = new ArrayList<>();
        adapter = new UniversalAdapter(items, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void setupListeners() {
        // Tab layout listener
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                String[] tabNames = {"Inbox", "Attachments", "Starred", "More"};
                if (position < tabNames.length) {
                    Toast.makeText(MainActivity.this,
                            tabNames[position], Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_inbox) {
                Toast.makeText(this, "Inbox", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_shopping) {
                Toast.makeText(this, "Shopping", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_receipts) {
                Toast.makeText(this, "Receipts", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_subscriptions) {
                Toast.makeText(this, "Subscriptions", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_more) {
                Toast.makeText(this, "More", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }

    private void loadAllItems() {
        // Add banner
        items.add("BANNER");

        // Add TODAY header
        items.add("TODAY");

        // Add TODAY emails
        items.add(new Email(
                "The Huston",
                "Last chance to save big on tech!",
                "Want contactless shopping? Try sa...",
                "Just now",
                false,
                true,
                R.drawable.circle_blue
        ));

        items.add(new Email(
                "Jonathan, David, Susan",
                "Adding a roommate to the lease",
                "Hi, my name is Susan Lee and I sa...",
                "5m",
                false,
                true,
                R.drawable.circle_orange
        ));

        items.add(new Email(
                "Windy Airlines",
                "Summer sale on one way flights",
                "Travel for cheap this month with n...",
                "1h",
                true,
                true,
                R.drawable.circle_red
        ));

        items.add(new Email(
                "Miranda Le",
                "Roadmap for launch",
                "Hey, Could you send the file again...",
                "2h",
                false,
                true,
                R.drawable.circle_purple
        ));

        items.add(new Email(
                "Tech Store",
                "Your order has been shipped",
                "Track your package delivery...",
                "3h",
                false,
                true,
                R.drawable.circle_green
        ));

        items.add(new Email(
                "Sarah Johnson",
                "Meeting rescheduled",
                "The meeting has been moved to...",
                "4h",
                false,
                true,
                R.drawable.circle_teal
        ));

        // Add YESTERDAY header
        items.add("YESTERDAY");

        // Add YESTERDAY emails
        items.add(new Email(
                "Pamela Young",
                "Hotel Orlando Trip",
                "Booking confirmation for your stay...",
                "1d",
                false,
                false,
                R.drawable.circle_blue
        ));

        items.add(new Email(
                "Netflix",
                "New releases this week",
                "Check out the latest movies and...",
                "1d",
                false,
                false,
                R.drawable.circle_red
        ));

        items.add(new Email(
                "Amazon",
                "Deals you don't want to miss",
                "Save up to 50% on selected items...",
                "1d",
                true,
                false,
                R.drawable.circle_orange
        ));

        items.add(new Email(
                "LinkedIn",
                "You appeared in 15 searches",
                "Your profile is getting attention...",
                "1d",
                false,
                false,
                R.drawable.circle_blue
        ));

        items.add(new Email(
                "Bank Alert",
                "Transaction notification",
                "Your account was debited $50.00...",
                "1d",
                false,
                false,
                R.drawable.circle_purple
        ));

        items.add(new Email(
                "GitHub",
                "New activity on your repository",
                "Someone starred your project...",
                "1d",
                false,
                false,
                R.drawable.circle_teal
        ));

        adapter.notifyDataSetChanged();
    }

    @Override
    public void onEmailClick(Email email, int position) {
        Intent intent = new Intent(MainActivity.this, EmailListActivity.class);
        intent.putExtra("sender", email.getSenderName());
        intent.putExtra("subject", email.getSubject());
        startActivity(intent);

        email.setUnread(false);
        adapter.notifyItemChanged(position);
    }

    @Override
    public void onStarClick(Email email, int position) {
        String message = email.isStarred() ? "Starred" : "Unstarred";
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}