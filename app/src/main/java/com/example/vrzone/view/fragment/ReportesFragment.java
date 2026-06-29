package com.example.vrzone.view.fragment;

import com.example.vrzone.view.adapter.ReportesAdapter;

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

import com.example.vrzone.databinding.FragmentReportesBinding;
import com.example.vrzone.viewmodel.ReportesViewModel;

public class ReportesFragment extends Fragment {

    private FragmentReportesBinding binding;
    private ReportesViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentReportesBinding.inflate(inflater, container, false);

        binding.rvReporte.setLayoutManager(new LinearLayoutManager(getContext()));

        viewModel = new ViewModelProvider(this).get(ReportesViewModel.class);

        viewModel.getReporte().observe(getViewLifecycleOwner(), lista -> {
            binding.rvReporte.setAdapter(new ReportesAdapter(lista));
        });

        viewModel.getMensajeToast().observe(getViewLifecycleOwner(), mensaje -> {
            Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
        });

        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarReporte();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
