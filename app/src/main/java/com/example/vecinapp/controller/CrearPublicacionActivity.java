package com.example.vecinapp.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import com.example.vecinapp.R;
import com.example.vecinapp.model.Publicacion;
import com.example.vecinapp.service.PublicacionService;
import com.example.vecinapp.model.PublicacionRepository;

public class CrearPublicacionActivity extends AppCompatActivity {
    public static final String EXTRA_PUBLICACION_ID = "listing_id";
    private EditText titleInput;
    private EditText descriptionInput;
    private EditText priceInput;
    private EditText neighborhoodInput;
    private EditText contactInput;
    private Spinner categorySpinner;
    private Spinner typeSpinner;
    private Spinner operationSpinner;
    private Spinner conditionSpinner;
    private Spinner distanceSpinner;
    private SwitchCompat availableSwitch;
    private PublicacionRepository repository;
    private int listingId = -1;
    private long createdAt;
    private int ratingTotal;
    private int ratingCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_publicacion);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(view -> finish());
        repository = new PublicacionRepository(this);
        titleInput = findViewById(R.id.etPublicacionTitle);
        descriptionInput = findViewById(R.id.etPublicacionDescription);
        priceInput = findViewById(R.id.etPublicacionPrice);
        neighborhoodInput = findViewById(R.id.etNeighborhood);
        contactInput = findViewById(R.id.etContactName);
        categorySpinner = findViewById(R.id.spPublicacionCategory);
        typeSpinner = findViewById(R.id.spPublicacionType);
        operationSpinner = findViewById(R.id.spPublicacionOperation);
        conditionSpinner = findViewById(R.id.spPublicacionCondition);
        distanceSpinner = findViewById(R.id.spPublicacionDistance);
        availableSwitch = findViewById(R.id.swPublicacionAvailable);
        setSpinner(categorySpinner, R.array.categories);
        setSpinner(typeSpinner, R.array.listing_types);
        setSpinner(operationSpinner, R.array.listing_operations);
        setSpinner(conditionSpinner, R.array.listing_conditions);
        setSpinner(distanceSpinner, R.array.listing_distances);
        operationSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                boolean sale = operationSpinner.getSelectedItemPosition() == 0;
                priceInput.setEnabled(sale);
                if (!sale) priceInput.setText("0");
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });
        listingId = getIntent().getIntExtra(EXTRA_PUBLICACION_ID, -1);
        if (listingId >= 0) {
            setTitle(R.string.edit_listing_title);
            repository.findPublicacion(listingId, listing -> {
                if (listing != null) populateForm(listing);
                else finish();
            });
        } else {
            createdAt = System.currentTimeMillis();
            contactInput.setText(getString(R.string.default_neighbor_name));
        }
        findViewById(R.id.btnSavePublicacion).setOnClickListener(view -> savePublicacion());
    }

    private void setSpinner(Spinner spinner, int arrayId) {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, arrayId, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void populateForm(Publicacion listing) {
        titleInput.setText(listing.title);
        descriptionInput.setText(listing.description);
        priceInput.setText(String.valueOf(listing.price));
        neighborhoodInput.setText(listing.neighborhood);
        contactInput.setText(listing.contactName);
        selectValue(categorySpinner, listing.category);
        selectValue(typeSpinner, listing.type);
        selectValue(operationSpinner, listing.operation);
        selectValue(conditionSpinner, listing.condition);
        selectValue(distanceSpinner, String.format(java.util.Locale.US, "%.1f km", listing.distanceKm));
        availableSwitch.setChecked(listing.available);
        createdAt = listing.createdAt;
        ratingTotal = listing.ratingTotal;
        ratingCount = listing.ratingCount;
    }

    private void selectValue(Spinner spinner, String value) {
        for (int index = 0; index < spinner.getCount(); index++) {
            if (spinner.getItemAtPosition(index).toString().equals(value)) {
                spinner.setSelection(index);
                return;
            }
        }
    }

    private void savePublicacion() {
        String title = titleInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        String priceText = priceInput.getText().toString().trim();
        String neighborhood = neighborhoodInput.getText().toString().trim();
        String contact = contactInput.getText().toString().trim();
        if (title.isEmpty()) { titleInput.setError(getString(R.string.error_required)); return; }
        if (description.isEmpty()) { descriptionInput.setError(getString(R.string.error_required)); return; }
        if (neighborhood.isEmpty()) { neighborhoodInput.setError(getString(R.string.error_required)); return; }
        if (contact.isEmpty()) { contactInput.setError(getString(R.string.error_required)); return; }
        double price = 0;
        try {
            if (!priceText.isEmpty()) price = Double.parseDouble(priceText);
        } catch (NumberFormatException exception) {
            priceInput.setError(getString(R.string.error_price_number));
            return;
        }
        double distance = Double.parseDouble(distanceSpinner.getSelectedItem().toString().replace(" km", ""));
        Publicacion listing = new Publicacion(title, description, categorySpinner.getSelectedItem().toString(), typeSpinner.getSelectedItem().toString(), operationSpinner.getSelectedItem().toString(), price, conditionSpinner.getSelectedItem().toString(), neighborhood, distance, contact, availableSwitch.isChecked(), ratingTotal, ratingCount, createdAt);
        String rule = PublicacionService.validate(listing);
        if (rule != null) {
            if ("title".equals(rule)) titleInput.setError(getString(R.string.error_title_short));
            else if ("description".equals(rule)) descriptionInput.setError(getString(R.string.error_description_short));
            else if ("sale_price".equals(rule)) priceInput.setError(getString(R.string.error_sale_price));
            else if ("no_sale_price".equals(rule)) Toast.makeText(this, R.string.error_no_sale_price, Toast.LENGTH_LONG).show();
            else if ("distance".equals(rule)) Toast.makeText(this, R.string.error_distance, Toast.LENGTH_LONG).show();
            return;
        }
        if (listingId >= 0) {
            listing.id = listingId;
            repository.updatePublicacion(listing, ignored -> {
                Toast.makeText(this, R.string.listing_updated, Toast.LENGTH_SHORT).show();
                finish();
            });
        } else {
            repository.insertPublicacion(listing, ignored -> {
                Toast.makeText(this, R.string.listing_created, Toast.LENGTH_SHORT).show();
                finish();
            });
        }
    }
}
