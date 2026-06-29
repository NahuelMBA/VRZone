package com.example.vrzone.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.Experiencia;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ExperienciasViewModel extends AndroidViewModel {

    private MutableLiveData<List<Experiencia>> experiencias = new MutableLiveData<>();
    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();

    public ExperienciasViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Experiencia>> getExperiencias() {
        return experiencias;
    }

    public LiveData<String> getMensajeToast() {
        return mensajeToast;
    }

    public void cargarExperiencias() {
        ApiClient.getApi().obtenerExperiencias().enqueue(new Callback<List<Experiencia>>() {
            @Override
            public void onResponse(Call<List<Experiencia>> call, Response<List<Experiencia>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    experiencias.setValue(response.body());
                } else {
                    mensajeToast.setValue("Error al cargar la lista");
                }
            }

            @Override
            public void onFailure(Call<List<Experiencia>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
