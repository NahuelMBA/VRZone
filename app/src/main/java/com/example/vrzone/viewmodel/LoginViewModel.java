package com.example.vrzone.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.vrzone.api.ApiClient;
import com.example.vrzone.model.LoginRequest;
import com.example.vrzone.model.Usuario;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginViewModel extends AndroidViewModel {

    private MutableLiveData<Boolean> loginExitoso = new MutableLiveData<>();
    private MutableLiveData<String> mensajeToast = new MutableLiveData<>();

    public LoginViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Boolean> getLoginExitoso() {
        return loginExitoso;
    }

    public LiveData<String> getMensajeToast() {
        return mensajeToast;
    }

    private void guardarSesion(Usuario usuario) {
        SharedPreferences sp = getApplication().getSharedPreferences("sesion", Context.MODE_PRIVATE);
        sp.edit()
                .putInt("idUsuario", usuario.getIdUsuario())
                .putString("nombreUsuario", usuario.getNombreUsuario())
                .putString("rol", usuario.getRol())
                .apply();
    }

    public void login(String usuario, String clave) {
        if (usuario.isEmpty() || clave.isEmpty()) {
            mensajeToast.setValue("Complete todos los campos");
            return;
        }

        LoginRequest datos = new LoginRequest(usuario, clave);
        ApiClient.getApi().login(datos).enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful() && response.body() != null) {
                    guardarSesion(response.body());
                    loginExitoso.setValue(true);
                } else {
                    mensajeToast.setValue("Usuario o contraseña incorrectos");
                }
            }

            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                mensajeToast.setValue("Error de conexión");
            }
        });
    }
}
