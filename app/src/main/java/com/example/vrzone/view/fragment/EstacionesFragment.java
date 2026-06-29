package com.example.vrzone.view.fragment;

import com.example.vrzone.view.adapter.EstacionesAdapter;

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
import com.example.vrzone.viewmodel.EstacionesViewModel;

public class EstacionesFragment extends Fragment {

    private FragmentListaBinding binding;
    private EstacionesViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentListaBinding.inflate(inflater, container, false);

        binding.rvLista.setLayoutManager(new LinearLayoutManager(getContext()));

        viewModel = new ViewModelProvider(this).get(EstacionesViewModel.class);

        viewModel.getEstaciones().observe(getViewLifecycleOwner(), lista -> {
            binding.rvLista.setAdapter(new EstacionesAdapter(lista));
        });

        viewModel.getMensajeToast().observe(getViewLifecycleOwner(), mensaje -> {
            Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
        });

        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarEstaciones();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
