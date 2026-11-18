package com.example.vecinapp.model;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.concurrent.Executors;

@Database(entities = {Publicacion.class, Request.class, ChatMessage.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase instance;

    public abstract PublicacionDao publicacionDao();
    public abstract RequestDao requestDao();
    public abstract ChatDao chatDao();

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "vecinapp.db")
                            .addCallback(new Callback() {
                                @Override
                                public void onCreate(SupportSQLiteDatabase database) {
                                    super.onCreate(database);
                                    Executors.newSingleThreadExecutor().execute(() -> {
                                        PublicacionDao dao = getInstance(context).publicacionDao();
                                        long now = System.currentTimeMillis();
                                        dao.insert(new Publicacion("Taladro percutor", "Taladro funcional para reparaciones del hogar. Se presta por día.", "Herramientas", "Artículo", "Préstamo", 0, "Buen estado", "Pueblo Libre", 0.8, "María", true, 10, 2, now - 500000));
                                        dao.insert(new Publicacion("Clases de matemática", "Refuerzo escolar para primaria y secundaria.", "Servicios", "Servicio", "Intercambio", 0, "Disponible", "San Miguel", 1.4, "Luis", true, 15, 3, now - 400000));
                                        dao.insert(new Publicacion("Bicicleta urbana", "Bicicleta aro 26, lista para usar.", "Deportes", "Artículo", "Venta", 180, "Buen estado", "Magdalena", 2.1, "Rosa", true, 8, 2, now - 300000));
                                        dao.insert(new Publicacion("Mesa plegable", "Mesa compacta ideal para reuniones y eventos.", "Hogar", "Artículo", "Préstamo", 0, "Como nueva", "Pueblo Libre", 0.6, "Jorge", true, 12, 3, now - 200000));
                                        dao.insert(new Publicacion("Paseo de perros", "Paseo de 45 minutos por el parque del barrio.", "Servicios", "Servicio", "Intercambio", 0, "Disponible", "Jesús María", 2.8, "Ana", true, 9, 2, now - 100000));
                                    });
                                }
                            })
                            .build();
                }
            }
        }
        return instance;
    }
}
