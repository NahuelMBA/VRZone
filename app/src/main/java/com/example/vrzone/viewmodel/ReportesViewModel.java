package com.example.vrzone.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.ReporteExperiencia;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ReportesViewModel extends AndroidViewModel {

    private MutableLiveData<List<ReporteExperiencia>> reporte = new MutableLiveData<>();
    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();

    public ReportesViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<ReporteExperiencia>> getReporte() {
        return reporte;
    }

    public LiveData<String> getMensajeToast() {
        return mensajeToast;
    }

    public void cargarReporte() {
        ApiClient.getApi().experienciasMasReservadas().enqueue(new Callback<List<ReporteExperiencia>>() {
            @Override
            public void onResponse(Call<List<ReporteExperiencia>> call, Response<List<ReporteExperiencia>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    reporte.setValue(response.body());
                } else {
                    mensajeToast.setValue("Error al cargar el reporte");
                }
            }

            @Override
            public void onFailure(Call<List<ReporteExperiencia>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
