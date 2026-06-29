package com.example.vrzone.view.fragment;

import com.example.vrzone.view.adapter.ExperienciasAdapter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.vrzone.databinding.FragmentListaBinding;
import com.example.vrzone.viewmodel.ExperienciasViewModel;

public class ExperienciasFragment extends Fragment {

    private FragmentListaBinding binding;
    private ExperienciasViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentListaBinding.inflate(inflater, container, false);

        binding.rvLista.setLayoutManager(new LinearLayoutManager(getContext()));

        viewModel = new ViewModelProvider(this).get(ExperienciasViewModel.class);

        viewModel.getExperiencias().observe(getViewLifecycleOwner(), lista -> {
            binding.rvLista.setAdapter(new ExperienciasAdapter(lista));
        });

        viewModel.getMensajeToast().observe(getViewLifecycleOwner(), mensaje -> {
            Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
        });

        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarExperiencias();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
