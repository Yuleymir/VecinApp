package com.example.vecinapp.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.vecinapp.R;
import com.example.vecinapp.model.Publicacion;
import com.example.vecinapp.service.PublicacionService;
import com.example.vecinapp.model.PublicacionRepository;

public class DetallePublicacionActivity extends AppCompatActivity {
    public static final String EXTRA_PUBLICACION_ID = "listing_id";
    private PublicacionRepository repository;
    private Publicacion listing;
    private int listingId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_publicacion);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(view -> finish());
        repository = new PublicacionRepository(this);
        listingId = getIntent().getIntExtra(EXTRA_PUBLICACION_ID, -1);
        if (listingId < 0) { finish(); return; }
        findViewById(R.id.btnRequestPublicacion).setOnClickListener(view -> requestPublicacion());
        findViewById(R.id.btnRatePublicacion).setOnClickListener(view -> ratePublicacion());
        repository.findPublicacion(listingId, result -> {
            if (result == null) { finish(); return; }
            listing = result;
            showPublicacion();
        });
    }

    private void showPublicacion() {
        setText(R.id.tvDetailTitle, listing.title);
        setText(R.id.tvDetailDescription, listing.description);
        setText(R.id.tvDetailCategory, getString(R.string.detail_category, listing.category, listing.type));
        setText(R.id.tvDetailOperation, listing.operation);
        setText(R.id.tvDetailPrice, "Venta".equals(listing.operation) ? getString(R.string.price_amount, listing.price) : getString(R.string.no_cost));
        setText(R.id.tvDetailCondition, getString(R.string.detail_condition, listing.condition));
        setText(R.id.tvDetailNeighborhood, getString(R.string.detail_neighborhood, listing.neighborhood, listing.distanceKm));
        setText(R.id.tvDetailOwner, getString(R.string.detail_owner, listing.contactName));
        setText(R.id.tvDetailRating, getString(R.string.rating_value, listing.ratingCount == 0 ? 0f : (float) listing.ratingTotal / listing.ratingCount, listing.ratingCount));
        setText(R.id.tvDetailAvailability, listing.available ? getString(R.string.available) : getString(R.string.unavailable));
        findViewById(R.id.btnRequestPublicacion).setEnabled(listing.available);
    }

    private void setText(int viewId, String value) {
        ((TextView) findViewById(viewId)).setText(value);
    }

    private void requestPublicacion() {
        if (!PublicacionService.canRequest(listing, getString(R.string.default_neighbor_name))) {
            Toast.makeText(this, R.string.error_own_listing, Toast.LENGTH_LONG).show();
            return;
        }
        Intent intent = new Intent(this, CrearSolicitudActivity.class);
        intent.putExtra(CrearSolicitudActivity.EXTRA_LISTING_TITLE, listing.title);
        startActivity(intent);
    }

    private void ratePublicacion() {
        String[] options = getResources().getStringArray(R.array.rating_options);
        new AlertDialog.Builder(this)
                .setTitle(R.string.rate_listing_title)
                .setItems(options, (dialog, which) -> {
                    listing.ratingTotal = PublicacionService.ratingTotalAfter(listing.ratingTotal, which + 1);
                    listing.ratingCount++;
                    repository.updatePublicacion(listing, ignored -> {
                        showPublicacion();
                        Toast.makeText(this, R.string.rating_saved, Toast.LENGTH_SHORT).show();
                    });
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.detail_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menuEditPublicacion) {
            Intent intent = new Intent(this, CrearPublicacionActivity.class);
            intent.putExtra(CrearPublicacionActivity.EXTRA_PUBLICACION_ID, listingId);
            startActivity(intent);
            return true;
        }
        if (item.getItemId() == R.id.menuDeletePublicacion) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.delete_listing_title)
                    .setMessage(R.string.delete_listing_confirmation)
                    .setNegativeButton(R.string.cancel, null)
                    .setPositiveButton(R.string.delete, (dialog, which) -> {
                        if (listing != null) repository.deletePublicacion(listing, ignored -> {
                            Toast.makeText(this, R.string.listing_deleted, Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    })
                    .show();
            return true;
        }
        if (item.getItemId() == R.id.menuOpenChat) {
            startActivity(new Intent(this, ChatActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
