package com.example.vecinapp.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vecinapp.R;
import com.example.vecinapp.model.Publicacion;
import com.example.vecinapp.model.PublicacionRepository;
import com.example.vecinapp.view.PublicacionAdapter;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private final List<Publicacion> allPublicaciones = new ArrayList<>();
    private PublicacionAdapter publicacionAdapter;
    private Spinner categorySpinner;
    private Spinner distanceSpinner;
    private TextView emptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        categorySpinner = findViewById(R.id.spCategoryFilter);
        distanceSpinner = findViewById(R.id.spDistanceFilter);
        emptyState = findViewById(R.id.tvEmptyState);
        RecyclerView recyclerView = findViewById(R.id.rvPublicacions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        publicacionAdapter = new PublicacionAdapter(this::openDetail);
        recyclerView.setAdapter(publicacionAdapter);
        setSpinner(categorySpinner, R.array.categories_filter);
        setSpinner(distanceSpinner, R.array.distance_options);
        AdapterView.OnItemSelectedListener filterListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyFilters();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                applyFilters();
            }
        };
        categorySpinner.setOnItemSelectedListener(filterListener);
        distanceSpinner.setOnItemSelectedListener(filterListener);
        findViewById(R.id.btnCrearPublicacion).setOnClickListener(view -> startActivity(new Intent(this, CrearPublicacionActivity.class)));
        findViewById(R.id.btnCreateRequest).setOnClickListener(view -> startActivity(new Intent(this, CrearSolicitudActivity.class)));
        new PublicacionRepository(this).observePublicaciones().observe(this, publicaciones -> {
            allPublicaciones.clear();
            allPublicaciones.addAll(publicaciones);
            applyFilters();
        });
    }

    private void setSpinner(Spinner spinner, int arrayId) {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, arrayId, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void applyFilters() {
        if (publicacionAdapter == null || categorySpinner == null || distanceSpinner == null) return;
        String category = categorySpinner.getSelectedItem() == null ? getString(R.string.filter_all) : categorySpinner.getSelectedItem().toString();
        String distanceOption = distanceSpinner.getSelectedItem() == null ? getString(R.string.filter_any_distance) : distanceSpinner.getSelectedItem().toString();
        double maxDistance = distanceOption.equals(getString(R.string.filter_any_distance)) ? 50 : Double.parseDouble(distanceOption.replace(" km", ""));
        List<Publicacion> filtered = new ArrayList<>();
        for (Publicacion publicacion : allPublicaciones) {
            boolean matchesCategory = category.equals(getString(R.string.filter_all)) || category.equals(publicacion.category);
            if (matchesCategory && publicacion.distanceKm <= maxDistance) filtered.add(publicacion);
        }
        publicacionAdapter.setPublicaciones(filtered);
        emptyState.setVisibility(filtered.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void openDetail(Publicacion listing) {
        Intent intent = new Intent(this, DetallePublicacionActivity.class);
        intent.putExtra(DetallePublicacionActivity.EXTRA_PUBLICACION_ID, listing.id);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_crear_publicacion) {
            startActivity(new Intent(this, CrearPublicacionActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.menuNewRequest) {
            startActivity(new Intent(this, CrearSolicitudActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.menuChat) {
            startActivity(new Intent(this, ChatActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
