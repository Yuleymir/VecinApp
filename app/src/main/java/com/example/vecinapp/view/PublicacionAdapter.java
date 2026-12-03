package com.example.vecinapp.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vecinapp.R;
import com.example.vecinapp.model.Publicacion;
import java.util.ArrayList;
import java.util.List;

public class PublicacionAdapter extends RecyclerView.Adapter<PublicacionAdapter.PublicacionViewHolder> {
    private final List<Publicacion> publicaciones = new ArrayList<>();
    private final OnPublicacionClickListener listener;

    public PublicacionAdapter(OnPublicacionClickListener listener) {
        this.listener = listener;
    }

    public void setPublicaciones(List<Publicacion> items) {
        publicaciones.clear();
        publicaciones.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PublicacionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_publicacion, parent, false);
        return new PublicacionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PublicacionViewHolder holder, int position) {
        Publicacion publicacion = publicaciones.get(position);
        holder.title.setText(publicacion.title);
        holder.meta.setText(holder.itemView.getContext().getString(
                R.string.listing_card_meta, publicacion.category, publicacion.operation, publicacion.neighborhood));
        holder.price.setText("Venta".equals(publicacion.operation)
                ? holder.itemView.getContext().getString(R.string.price_amount, publicacion.price)
                : holder.itemView.getContext().getString(R.string.no_cost));
        holder.distance.setText(holder.itemView.getContext().getString(R.string.distance_value, publicacion.distanceKm));
        holder.rating.setText(holder.itemView.getContext().getString(
                R.string.rating_value,
                publicacion.ratingCount == 0 ? 0f : (float) publicacion.ratingTotal / publicacion.ratingCount,
                publicacion.ratingCount));
        holder.availability.setText(publicacion.available ? R.string.available : R.string.unavailable);


        if (holder.icon != null) {
            String titulo = publicacion.title != null ? publicacion.title.toLowerCase() : "";
            String cat = publicacion.category != null ? publicacion.category.toLowerCase() : "";

            if (titulo.contains("perro") || titulo.contains("mascota") || titulo.contains("gato")) {
                holder.icon.setImageResource(R.drawable.ic_cat_mascotas);
            } else if (titulo.contains("bicicleta") || titulo.contains("pelota") || cat.contains("deporte")) {
                holder.icon.setImageResource(R.drawable.ic_cat_deportes);
            } else if (titulo.contains("clase") || titulo.contains("matemática") || titulo.contains("libro")) {
                holder.icon.setImageResource(R.drawable.ic_cat_educacion);
            } else if (titulo.contains("mesa") || titulo.contains("silla") || cat.contains("hogar")) {
                holder.icon.setImageResource(R.drawable.ic_cat_hogar);
            } else {
                holder.icon.setImageResource(R.drawable.ic_cat_servicios);
            }
        }

        holder.itemView.setOnClickListener(view -> listener.onPublicacionClick(publicacion));
    }

    @Override
    public int getItemCount() {
        return publicaciones.size();
    }

    static class PublicacionViewHolder extends RecyclerView.ViewHolder {
        final ImageView icon;
        final TextView title;
        final TextView meta;
        final TextView price;
        final TextView distance;
        final TextView rating;
        final TextView availability;

        PublicacionViewHolder(@NonNull View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.imgCategoria);
            title = itemView.findViewById(R.id.tvPublicacionTitle);
            meta = itemView.findViewById(R.id.tvPublicacionMeta);
            price = itemView.findViewById(R.id.tvPublicacionPrice);
            distance = itemView.findViewById(R.id.tvPublicacionDistance);
            rating = itemView.findViewById(R.id.tvPublicacionRating);
            availability = itemView.findViewById(R.id.tvPublicacionAvailability);
        }
    }

    public interface OnPublicacionClickListener {
        void onPublicacionClick(Publicacion listing);
    }
}
