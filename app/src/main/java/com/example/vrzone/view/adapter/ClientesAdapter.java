package com.example.vrzone.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vrzone.R;
import com.example.vrzone.model.Cliente;

import java.util.List;

public class ClientesAdapter extends RecyclerView.Adapter<ClientesAdapter.ViewHolder> {

    private List<Cliente> lista;

    public ClientesAdapter(List<Cliente> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cliente, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Cliente cliente = lista.get(position);
        holder.tvNombre.setText(cliente.getNombre() + " " + cliente.getApellido());
        holder.tvDni.setText("DNI: " + cliente.getDni());
        holder.tvTelefono.setText("Celular: " + cliente.getTelefono());
        holder.tvEmail.setText("Email: " + cliente.getEmail());

        int cantidad = cliente.getCantidadPersonas();
        String texto = cantidad == 1 ? "1 persona" : cantidad + " personas";
        holder.tvCantidadPersonas.setText("Grupo: " + texto);

        String jugadores = cliente.getJugadores();
        holder.tvJugadores.setText("Integrantes: " + (jugadores != null && !jugadores.isEmpty() ? jugadores : "-"));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDni, tvTelefono, tvEmail, tvJugadores, tvCantidadPersonas;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDni = itemView.findViewById(R.id.tvDni);
            tvTelefono = itemView.findViewById(R.id.tvTelefono);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvJugadores = itemView.findViewById(R.id.tvJugadores);
            tvCantidadPersonas = itemView.findViewById(R.id.tvCantidadPersonas);
        }
    }
}
