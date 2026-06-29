package com.example.vrzone.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vrzone.R;
import com.example.vrzone.model.ReporteExperiencia;

import java.util.List;

public class ReportesAdapter extends RecyclerView.Adapter<ReportesAdapter.ViewHolder> {

    private List<ReporteExperiencia> lista;

    public ReportesAdapter(List<ReporteExperiencia> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reporte, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ReporteExperiencia item = lista.get(position);
        holder.tvExperiencia.setText(item.getExperiencia());
        holder.tvCantidad.setText(String.valueOf(item.getCantidad()));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvExperiencia, tvCantidad;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvExperiencia = itemView.findViewById(R.id.tvExperiencia);
            tvCantidad = itemView.findViewById(R.id.tvCantidad);
        }
    }
}
