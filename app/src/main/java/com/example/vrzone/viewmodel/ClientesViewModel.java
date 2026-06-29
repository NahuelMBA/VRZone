package com.example.vrzone.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.Cliente;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ClientesViewModel extends AndroidViewModel {

    private MutableLiveData<List<Cliente>> clientes = new MutableLiveData<>();
    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();

    public ClientesViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Cliente>> getClientes() {
        return clientes;
    }

    public LiveData<String> getMensajeToast() {
        return mensajeToast;
    }

    public void cargarClientes() {
        ApiClient.getApi().obtenerClientes().enqueue(new Callback<List<Cliente>>() {
            @Override
            public void onResponse(Call<List<Cliente>> call, Response<List<Cliente>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    clientes.setValue(response.body());
                } else {
                    mensajeToast.setValue("Error al cargar la lista");
                }
            }

            @Override
            public void onFailure(Call<List<Cliente>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
