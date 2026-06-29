package com.example.vrzone.view.adapter;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vrzone.R;
import com.example.vrzone.model.Reserva;

import java.util.List;

public class ReservasAdapter extends RecyclerView.Adapter<ReservasAdapter.ViewHolder> {

    private List<Reserva> lista;
    private OnCancelarListener listener;

    public interface OnCancelarListener {
        void onCancelar(Reserva reserva);
    }

    public ReservasAdapter(List<Reserva> lista, OnCancelarListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reserva, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Reserva reserva = lista.get(position);

        String fecha = reserva.getFecha();
        if (fecha != null && fecha.contains("T")) {
            fecha = fecha.split("T")[0];
        }
        holder.tvFecha.setText(formatearFecha(fecha));
        holder.tvHorario.setText(reserva.getHoraInicio() + " - " + reserva.getHoraFin());

        if (reserva.getCliente() != null) {
            holder.tvCliente.setText(reserva.getCliente().getNombre() + " " + reserva.getCliente().getApellido());
        }

        holder.tvExperiencia.setText(reserva.getExperiencia() != null ? reserva.getExperiencia().getNombre() : "-");
        holder.tvEstacion.setText(reserva.getEstacion() != null ? reserva.getEstacion().getNombre() : "-");

        String jugadores = reserva.getJugadores();
        holder.tvJugadores.setText(jugadores != null && !jugadores.isEmpty() ? jugadores : "-");

        holder.tvEstado.setText(reserva.getEstado());
        if ("Cancelada".equals(reserva.getEstado())) {
            holder.tvEstado.setTextColor(Color.parseColor("#F85149"));
            holder.btnCancelar.setVisibility(View.GONE);
        } else {
            holder.tvEstado.setTextColor(Color.parseColor("#3FB950"));
            holder.btnCancelar.setVisibility(View.VISIBLE);
        }

        holder.btnCancelar.setOnClickListener(v -> listener.onCancelar(reserva));

        holder.itemView.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putSerializable("reserva", reserva);
            Navigation.findNavController(v).navigate(R.id.action_reservas_a_detalle, bundle);
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    private String formatearFecha(String fecha) {
        if (fecha == null || !fecha.contains("-")) {
            return fecha;
        }
        String[] partes = fecha.split("-");
        if (partes.length != 3) {
            return fecha;
        }
        return partes[2] + "/" + partes[1] + "/" + partes[0];
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCliente, tvFecha, tvHorario, tvEstacion, tvExperiencia, tvJugadores, tvEstado;
        Button btnCancelar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCliente = itemView.findViewById(R.id.tvCliente);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            tvHorario = itemView.findViewById(R.id.tvHorario);
            tvEstacion = itemView.findViewById(R.id.tvEstacion);
            tvExperiencia = itemView.findViewById(R.id.tvExperiencia);
            tvJugadores = itemView.findViewById(R.id.tvJugadores);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            btnCancelar = itemView.findViewById(R.id.btnCancelar);
        }
    }
}
