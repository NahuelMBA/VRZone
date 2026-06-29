package com.example.vrzone.view.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.vrzone.databinding.FragmentDetalleReservaBinding;
import com.example.vrzone.model.Reserva;

public class DetalleReservaFragment extends Fragment {

    private FragmentDetalleReservaBinding binding;
    private Reserva reserva;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDetalleReservaBinding.inflate(inflater, container, false);

        if (getArguments() != null) {
            reserva = (Reserva) getArguments().getSerializable("reserva");
        }

        mostrarReserva();

        return binding.getRoot();
    }

    private void mostrarReserva() {
        if (reserva == null) {
            return;
        }

        String fecha = reserva.getFecha();
        if (fecha != null && fecha.contains("T")) {
            fecha = fecha.split("T")[0];
        }
        binding.tvFecha.setText(fecha);
        binding.tvHorario.setText(reserva.getHoraInicio() + " - " + reserva.getHoraFin());

        binding.tvEstado.setText(reserva.getEstado());
        if ("Cancelada".equals(reserva.getEstado())) {
            binding.tvEstado.setTextColor(Color.parseColor("#F85149"));
        } else {
            binding.tvEstado.setTextColor(Color.parseColor("#3FB950"));
        }

        if (reserva.getCliente() != null) {
            binding.tvCliente.setText(reserva.getCliente().getNombre() + " " + reserva.getCliente().getApellido());
            binding.tvClienteDni.setText("DNI: " + reserva.getCliente().getDni());
            binding.tvClienteContacto.setText(reserva.getCliente().getTelefono() + " · " + reserva.getCliente().getEmail());
            int cantidad = reserva.getCliente().getCantidadPersonas();
            String texto = cantidad == 1 ? "1 persona" : cantidad + " personas";
            binding.tvClienteCantidad.setText("Grupo: " + texto);
        }

        String jugadores = reserva.getJugadores();
        binding.tvJugadores.setText(jugadores != null && !jugadores.isEmpty() ? jugadores : "-");

        if (reserva.getExperiencia() != null) {
            binding.tvExperiencia.setText(reserva.getExperiencia().getNombre());
            binding.tvExperienciaDetalle.setText(reserva.getExperiencia().getGenero()
                    + " · " + reserva.getExperiencia().getDuracionMinutos() + " min · +"
                    + reserva.getExperiencia().getEdadMinima() + " años");
        }

        if (reserva.getEstacion() != null) {
            binding.tvEstacion.setText(reserva.getEstacion().getNombre());
            binding.tvEstacionDescripcion.setText(reserva.getEstacion().getDescripcion());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
