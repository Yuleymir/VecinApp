package com.example.vecinapp.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.vecinapp.R;
import com.example.vecinapp.model.Request;
import com.example.vecinapp.model.PublicacionRepository;

public class CrearSolicitudActivity extends AppCompatActivity {
    public static final String EXTRA_LISTING_TITLE = "listing_title";
    private EditText titleInput;
    private EditText descriptionInput;
    private EditText neighborhoodInput;
    private EditText requesterInput;
    private Spinner categorySpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solicitud);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(view -> finish());
        titleInput = findViewById(R.id.etRequestTitle);
        descriptionInput = findViewById(R.id.etRequestDescription);
        neighborhoodInput = findViewById(R.id.etRequestNeighborhood);
        requesterInput = findViewById(R.id.etRequesterName);
        categorySpinner = findViewById(R.id.spRequestCategory);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);
        String listingTitle = getIntent().getStringExtra(EXTRA_LISTING_TITLE);
        if (listingTitle != null) {
            titleInput.setText(getString(R.string.request_for_listing, listingTitle));
            descriptionInput.setText(getString(R.string.request_message_hint));
        }
        requesterInput.setText(getString(R.string.default_neighbor_name));
        findViewById(R.id.btnSendRequest).setOnClickListener(view -> saveRequest());
    }

    private void saveRequest() {
        String title = titleInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        String neighborhood = neighborhoodInput.getText().toString().trim();
        String requester = requesterInput.getText().toString().trim();
        if (title.isEmpty()) { titleInput.setError(getString(R.string.error_required)); return; }
        if (description.isEmpty()) { descriptionInput.setError(getString(R.string.error_required)); return; }
        if (neighborhood.isEmpty()) { neighborhoodInput.setError(getString(R.string.error_required)); return; }
        if (requester.isEmpty()) { requesterInput.setError(getString(R.string.error_required)); return; }
        Request request = new Request(title, description, categorySpinner.getSelectedItem().toString(), neighborhood, requester, System.currentTimeMillis());
        new PublicacionRepository(this).addRequest(request, ignored -> {
            Toast.makeText(this, R.string.request_saved, Toast.LENGTH_LONG).show();
            finish();
        });
    }
}
