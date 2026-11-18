package com.example.vecinapp.model;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PublicacionRepository {
    private final PublicacionDao publicacionDao;
    private final RequestDao requestDao;
    private final ChatDao chatDao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public PublicacionRepository(Context context) {
        AppDatabase database = AppDatabase.getInstance(context);
        publicacionDao = database.publicacionDao();
        requestDao = database.requestDao();
        chatDao = database.chatDao();
    }

    public LiveData<List<Publicacion>> observePublicaciones() {
        return publicacionDao.observeAll();
    }

    public LiveData<List<Request>> observeRequests() {
        return requestDao.observeAll();
    }

    public LiveData<List<ChatMessage>> observeMessages() {
        return chatDao.observeAll();
    }

    public void insertPublicacion(Publicacion listing, ResultCallback<Long> callback) {
        executor.execute(() -> {
            long id = publicacionDao.insert(listing);
            mainHandler.post(() -> callback.onResult(id));
        });
    }

    public void updatePublicacion(Publicacion listing, ResultCallback<Void> callback) {
        executor.execute(() -> {
            publicacionDao.update(listing);
            mainHandler.post(() -> callback.onResult(null));
        });
    }

    public void deletePublicacion(Publicacion listing, ResultCallback<Void> callback) {
        executor.execute(() -> {
            publicacionDao.delete(listing);
            mainHandler.post(() -> callback.onResult(null));
        });
    }

    public void findPublicacion(int id, ResultCallback<Publicacion> callback) {
        executor.execute(() -> {
            Publicacion listing = publicacionDao.findById(id);
            mainHandler.post(() -> callback.onResult(listing));
        });
    }

    public void addRequest(Request request, ResultCallback<Long> callback) {
        executor.execute(() -> {
            long id = requestDao.insert(request);
            mainHandler.post(() -> callback.onResult(id));
        });
    }

    public void addMessage(ChatMessage message) {
        executor.execute(() -> chatDao.insert(message));
    }

    public interface ResultCallback<T> {
        void onResult(T result);
    }
}
