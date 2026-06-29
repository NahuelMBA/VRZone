package com.example.vrzone.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.Estacion;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EstacionesViewModel extends AndroidViewModel {

    private MutableLiveData<List<Estacion>> estaciones = new MutableLiveData<>();
    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();

    public EstacionesViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Estacion>> getEstaciones() {
        return estaciones;
    }

    public LiveData<String> getMensajeToast() {
        return mensajeToast;
    }

    public void cargarEstaciones() {
        ApiClient.getApi().obtenerEstaciones().enqueue(new Callback<List<Estacion>>() {
            @Override
            public void onResponse(Call<List<Estacion>> call, Response<List<Estacion>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    estaciones.setValue(response.body());
                } else {
                    mensajeToast.setValue("Error al cargar la lista");
                }
            }

            @Override
            public void onFailure(Call<List<Estacion>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
