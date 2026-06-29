package com.example.vrzone.view.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vrzone.R;
import com.example.vrzone.model.Estacion;

import java.util.List;

public class EstacionesAdapter extends RecyclerView.Adapter<EstacionesAdapter.ViewHolder> {

    private List<Estacion> lista;

    public EstacionesAdapter(List<Estacion> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_estacion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Estacion estacion = lista.get(position);
        holder.tvNombre.setText(estacion.getNombre());
        holder.tvDescripcion.setText(estacion.getDescripcion());
        if (estacion.isActiva()) {
            holder.tvEstado.setText("Activa");
            holder.tvEstado.setTextColor(Color.parseColor("#3FB950"));
        } else {
            holder.tvEstado.setText("Inactiva");
            holder.tvEstado.setTextColor(Color.parseColor("#F85149"));
        }
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDescripcion, tvEstado;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvEstado = itemView.findViewById(R.id.tvEstado);
        }
    }
}
