package com.example.vrzone.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.Reserva;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ReservasViewModel extends AndroidViewModel {

    private MutableLiveData<List<Reserva>> reservas = new MutableLiveData<>();
    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();

    public ReservasViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Reserva>> getReservas() {
        return reservas;
    }

    public LiveData<String> getMensajeToast() {
        return mensajeToast;
    }

    public void cargarReservas() {
        ApiClient.getApi().obtenerReservas(null).enqueue(new Callback<List<Reserva>>() {
            @Override
            public void onResponse(Call<List<Reserva>> call, Response<List<Reserva>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    reservas.setValue(response.body());
                } else {
                    mensajeToast.setValue("Error al cargar las reservas");
                }
            }

            @Override
            public void onFailure(Call<List<Reserva>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }

    public void cancelarReserva(int idReserva) {
        ApiClient.getApi().cancelarReserva(idReserva).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    mensajeToast.setValue("Reserva cancelada");
                    cargarReservas();
                } else {
                    mensajeToast.setValue("Error al cancelar");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
