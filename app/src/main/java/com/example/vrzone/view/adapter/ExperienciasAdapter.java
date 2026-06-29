package com.example.vrzone.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vrzone.R;
import com.example.vrzone.model.Experiencia;

import java.util.List;

public class ExperienciasAdapter extends RecyclerView.Adapter<ExperienciasAdapter.ViewHolder> {

    private List<Experiencia> lista;

    public ExperienciasAdapter(List<Experiencia> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_experiencia, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Experiencia experiencia = lista.get(position);
        holder.tvNombre.setText(experiencia.getNombre());
        holder.tvDescripcion.setText(experiencia.getDescripcion());
        holder.tvDetalle.setText(experiencia.getGenero() + " · " + experiencia.getDuracionMinutos() + " min · +" + experiencia.getEdadMinima() + " años");
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDescripcion, tvDetalle;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvDetalle = itemView.findViewById(R.id.tvDetalle);
        }
    }
}
