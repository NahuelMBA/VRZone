package com.example.vrzone.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.Cliente;
import com.example.vrzone.model.Estacion;
import com.example.vrzone.model.Experiencia;
import com.example.vrzone.model.Reserva;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NuevaReservaViewModel extends AndroidViewModel {

    private MutableLiveData<List<Cliente>> clientes = new MutableLiveData<>();
    private MutableLiveData<List<Estacion>> estaciones = new MutableLiveData<>();
    private MutableLiveData<List<Experiencia>> experiencias = new MutableLiveData<>();
    private MutableLiveData<List<String>> turnos = new MutableLiveData<>();
    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();
    private MutableLiveData<Boolean> reservaCreada = new MutableLiveData<>();

    public NuevaReservaViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Cliente>> getClientes() { return clientes; }
    public LiveData<List<Estacion>> getEstaciones() { return estaciones; }
    public LiveData<List<Experiencia>> getExperiencias() { return experiencias; }
    public LiveData<List<String>> getTurnos() { return turnos; }
    public LiveData<String> getMensajeToast() { return mensajeToast; }
    public LiveData<Boolean> getReservaCreada() { return reservaCreada; }

    public void cargarDatos() {
        ApiClient.getApi().obtenerClientes().enqueue(new Callback<List<Cliente>>() {
            @Override
            public void onResponse(Call<List<Cliente>> call, Response<List<Cliente>> response) {
                if (response.isSuccessful()) clientes.setValue(response.body());
            }
            @Override
            public void onFailure(Call<List<Cliente>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });

        ApiClient.getApi().obtenerExperiencias().enqueue(new Callback<List<Experiencia>>() {
            @Override
            public void onResponse(Call<List<Experiencia>> call, Response<List<Experiencia>> response) {
                if (response.isSuccessful()) experiencias.setValue(response.body());
            }
            @Override
            public void onFailure(Call<List<Experiencia>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });

        ApiClient.getApi().obtenerEstaciones().enqueue(new Callback<List<Estacion>>() {
            @Override
            public void onResponse(Call<List<Estacion>> call, Response<List<Estacion>> response) {
                if (response.isSuccessful()) estaciones.setValue(response.body());
            }
            @Override
            public void onFailure(Call<List<Estacion>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }

    public void cargarTurnos(String fecha, Estacion estacion) {
        if (fecha.isEmpty() || estacion == null) {
            mensajeToast.setValue("Elija la fecha y la estación primero");
            return;
        }
        ApiClient.getApi().obtenerTurnosDisponibles(fecha, estacion.getIdEstacion()).enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if (response.isSuccessful()) {
                    List<String> lista = response.body();
                    if (lista == null || lista.isEmpty()) {
                        mensajeToast.setValue("No hay turnos disponibles para esa fecha");
                    }
                    turnos.setValue(lista);
                }
            }
            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }

    public void crearReserva(Cliente cliente, Experiencia experiencia, Estacion estacion, String fecha, String turno, String jugadores) {
        if (cliente == null || experiencia == null || estacion == null) {
            mensajeToast.setValue("Seleccione cliente, experiencia y estación");
            return;
        }
        if (fecha.isEmpty() || turno == null || turno.isEmpty()) {
            mensajeToast.setValue("Elija la fecha y un turno disponible");
            return;
        }
        if (jugadores.isEmpty()) {
            mensajeToast.setValue("Ingrese los nombres de los jugadores");
            return;
        }

        Reserva reserva = new Reserva();
        reserva.setIdCliente(cliente.getIdCliente());
        reserva.setIdExperiencia(experiencia.getIdExperiencia());
        reserva.setIdEstacion(estacion.getIdEstacion());
        reserva.setFecha(fecha);
        reserva.setHoraInicio(turno);
        reserva.setHoraFin(calcularHoraFin(turno));
        reserva.setJugadores(jugadores);

        enviarReserva(reserva);
    }

    private String calcularHoraFin(String horaInicio) {
        int hora = Integer.parseInt(horaInicio.split(":")[0]);
        return String.format("%02d:00", hora + 1);
    }

    private void enviarReserva(Reserva reserva) {
        ApiClient.getApi().crearReserva(reserva).enqueue(new Callback<Reserva>() {
            @Override
            public void onResponse(Call<Reserva> call, Response<Reserva> response) {
                if (response.isSuccessful()) {
                    mensajeToast.setValue("Reserva creada");
                    reservaCreada.setValue(true);
                } else if (response.code() == 409) {
                    mensajeToast.setValue("La estación ya tiene una reserva en ese horario");
                } else {
                    mensajeToast.setValue("Error al crear la reserva");
                }
            }

            @Override
            public void onFailure(Call<Reserva> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
