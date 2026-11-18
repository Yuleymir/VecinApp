package com.example.vecinapp;

import com.example.vecinapp.model.Publicacion;
import com.example.vecinapp.service.PublicacionService;

import org.junit.Test;
import static org.junit.Assert.*;

public class PublicacionServiceTest {

    private Publicacion crearPublicacionValida() {
        return new Publicacion(
                "Taladro Percutor",
                "Taladro en excelente estado con juego de brocas.",
                "Herramientas",
                "Objeto",
                "Préstamo",
                0.0,
                "Bueno",
                "San Luis",
                2.5,
                "Carlos",
                true,
                0,
                0,
                System.currentTimeMillis()
        );
    }

    @Test
    public void validate_publicacionCorrecta_retornaNull() {
        Publicacion pub = crearPublicacionValida();
        assertNull(PublicacionService.validate(pub));
    }

    @Test
    public void validate_tituloMuyCorto_retornaErrorTitle() {
        Publicacion pub = crearPublicacionValida();
        pub.title = "TV";
        assertEquals("title", PublicacionService.validate(pub));
    }

    @Test
    public void validate_descripcionMuyCorta_retornaErrorDescription() {
        Publicacion pub = crearPublicacionValida();
        pub.description = "Muy corta";
        assertEquals("description", PublicacionService.validate(pub));
    }

    @Test
    public void validate_ventaConPrecioCero_retornaErrorSalePrice() {
        Publicacion pub = crearPublicacionValida();
        pub.operation = "Venta";
        pub.price = 0.0;
        assertEquals("sale_price", PublicacionService.validate(pub));
    }

    @Test
    public void validate_prestamoConPrecioMayorACero_retornaErrorNoSalePrice() {
        Publicacion pub = crearPublicacionValida();
        pub.operation = "Préstamo";
        pub.price = 50.0;
        assertEquals("no_sale_price", PublicacionService.validate(pub));
    }

    @Test
    public void validate_distanciaFueraDeRango_retornaErrorDistance() {
        Publicacion pub = crearPublicacionValida();
        pub.distanceKm = 60.0;
        assertEquals("distance", PublicacionService.validate(pub));
    }

    @Test
    public void canRequest_usuarioDistintoYDisponible_retornaTrue() {
        Publicacion pub = crearPublicacionValida();
        assertTrue(PublicacionService.canRequest(pub, "María"));
    }

    @Test
    public void canRequest_mismoUsuarioPropietario_retornaFalse() {
        Publicacion pub = crearPublicacionValida();
        assertFalse(PublicacionService.canRequest(pub, "carlos"));
    }

    @Test
    public void canRequest_publicacionNoDisponible_retornaFalse() {
        Publicacion pub = crearPublicacionValida();
        pub.available = false;
        assertFalse(PublicacionService.canRequest(pub, "María"));
    }

    @Test
    public void ratingTotalAfter_limitaCalificacionEntre1Y5() {
        assertEquals(15, PublicacionService.ratingTotalAfter(10, 8));
        assertEquals(11, PublicacionService.ratingTotalAfter(10, -2));
    }
}