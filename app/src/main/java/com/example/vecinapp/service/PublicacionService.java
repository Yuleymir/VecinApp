package com.example.vecinapp.service;

import com.example.vecinapp.model.Publicacion;

public class PublicacionService {
    public static String validate(Publicacion listing) {
        if (listing.title == null || listing.title.trim().length() < 3) return "title";
        if (listing.description == null || listing.description.trim().length() < 10) return "description";
        if (listing.category == null || listing.category.trim().isEmpty()) return "category";
        if (listing.price < 0) return "price";
        if ("Venta".equals(listing.operation) && listing.price <= 0) return "sale_price";
        if (!"Venta".equals(listing.operation) && listing.price != 0) return "no_sale_price";
        if (listing.neighborhood == null || listing.neighborhood.trim().isEmpty()) return "neighborhood";
        if (listing.distanceKm < 0 || listing.distanceKm > 50) return "distance";
        return null;
    }

    public static boolean canRequest(Publicacion listing, String requester) {
        return listing != null && listing.available && listing.contactName != null && !listing.contactName.equalsIgnoreCase(requester == null ? "" : requester.trim());
    }

    public static int ratingTotalAfter(int ratingTotal, int rating) {
        return ratingTotal + Math.max(1, Math.min(5, rating));
    }
}
