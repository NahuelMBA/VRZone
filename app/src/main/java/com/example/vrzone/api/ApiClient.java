package com.example.vrzone.api;

import com.example.vrzone.model.Cliente;
import com.example.vrzone.model.Estacion;
import com.example.vrzone.model.Experiencia;
import com.example.vrzone.model.LoginRequest;
import com.example.vrzone.model.Pago;
import com.example.vrzone.model.ReporteExperiencia;
import com.example.vrzone.model.Reserva;
import com.example.vrzone.model.Usuario;

import java.util.List;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public class ApiClient {
    private static final String BASE_URL = "http://localhost:5000/";

    public interface ApiVRZone {
        @POST("api/usuarios/login")
        Call<Usuario> login(@Body LoginRequest datos);

        @GET("api/clientes")
        Call<List<Cliente>> obtenerClientes();

        @POST("api/clientes")
        Call<Cliente> crearCliente(@Body Cliente cliente);

        @PUT("api/clientes/{id}")
        Call<Void> actualizarCliente(@Path("id") int id, @Body Cliente cliente);

        @DELETE("api/clientes/{id}")
        Call<Void> eliminarCliente(@Path("id") int id);

        @GET("api/estaciones")
        Call<List<Estacion>> obtenerEstaciones();

        @POST("api/estaciones")
        Call<Estacion> crearEstacion(@Body Estacion estacion);

        @GET("api/experiencias")
        Call<List<Experiencia>> obtenerExperiencias();

        @POST("api/experiencias")
        Call<Experiencia> crearExperiencia(@Body Experiencia experiencia);

        @GET("api/reservas")
        Call<List<Reserva>> obtenerReservas(@Query("estado") String estado);

        @GET("api/reservas/turnos-disponibles")
        Call<List<String>> obtenerTurnosDisponibles(@Query("fecha") String fecha, @Query("estacionId") int estacionId);

        @GET("api/reservas/{id}")
        Call<Reserva> obtenerReserva(@Path("id") int id);

        @POST("api/reservas")
        Call<Reserva> crearReserva(@Body Reserva reserva);

        @PUT("api/reservas/{id}/cancelar")
        Call<Void> cancelarReserva(@Path("id") int id);

        @POST("api/pagos")
        Call<Pago> registrarPago(@Body Pago pago);

        @GET("api/pagos/reserva/{idReserva}")
        Call<List<Pago>> obtenerPagosPorReserva(@Path("idReserva") int idReserva);

        @GET("api/reportes/experiencias-mas-reservadas")
        Call<List<ReporteExperiencia>> experienciasMasReservadas();
    }

    public static ApiVRZone getApi() {
        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(ScalarsConverterFactory.create())
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiVRZone.class);
    }
}
