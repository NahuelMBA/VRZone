package com.example.vrzone.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.Cliente;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NuevoClienteViewModel extends AndroidViewModel {

    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();
    private MutableLiveData<Boolean> guardadoExitoso = new MutableLiveData<>();

    public NuevoClienteViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getMensajeToast() {
        return mensajeToast;
    }

    public LiveData<Boolean> getGuardadoExitoso() {
        return guardadoExitoso;
    }

    public void guardarCliente(String nombre, String apellido, String dni, String email, String telefono, String cantidadPersonas, String jugadores) {
        if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty() || email.isEmpty() || telefono.isEmpty() || cantidadPersonas.isEmpty() || jugadores.isEmpty()) {
            mensajeToast.setValue("Complete todos los campos");
            return;
        }

        if (!email.contains("@")) {
            mensajeToast.setValue("El email debe contener @");
            return;
        }

        int cantidad = Integer.parseInt(cantidadPersonas);
        if (cantidad < 1) {
            mensajeToast.setValue("La cantidad de personas debe ser al menos 1");
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setDni(dni);
        cliente.setEmail(email);
        cliente.setTelefono(telefono);
        cliente.setCantidadPersonas(cantidad);
        cliente.setJugadores(jugadores);

        ApiClient.getApi().crearCliente(cliente).enqueue(new Callback<Cliente>() {
            @Override
            public void onResponse(Call<Cliente> call, Response<Cliente> response) {
                if (response.isSuccessful()) {
                    mensajeToast.setValue("Cliente guardado");
                    guardadoExitoso.setValue(true);
                } else {
                    mensajeToast.setValue("Error al guardar");
                }
            }

            @Override
            public void onFailure(Call<Cliente> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
