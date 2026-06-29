package com.example.vrzone.view.fragment;

import com.example.vrzone.view.adapter.ReservasAdapter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.vrzone.R;
import com.example.vrzone.databinding.FragmentReservasBinding;
import com.example.vrzone.viewmodel.ReservasViewModel;

public class ReservasFragment extends Fragment {

    private FragmentReservasBinding binding;
    private ReservasViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReservasBinding.inflate(inflater, container, false);

        binding.rvReservas.setLayoutManager(new LinearLayoutManager(getContext()));

        binding.fabNuevaReserva.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_reservas_a_nueva));

        viewModel = new ViewModelProvider(this).get(ReservasViewModel.class);

        viewModel.getReservas().observe(getViewLifecycleOwner(), lista -> {
            ReservasAdapter adapter = new ReservasAdapter(lista, reserva -> viewModel.cancelarReserva(reserva.getIdReserva()));
            binding.rvReservas.setAdapter(adapter);
        });

        viewModel.getMensajeToast().observe(getViewLifecycleOwner(), mensaje -> {
            Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
        });

        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarReservas();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
