package com.example.vrzone.view.fragment;

import com.example.vrzone.view.adapter.ClientesAdapter;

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
import com.example.vrzone.databinding.FragmentClientesBinding;
import com.example.vrzone.viewmodel.ClientesViewModel;

public class ClientesFragment extends Fragment {

    private FragmentClientesBinding binding;
    private ClientesViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentClientesBinding.inflate(inflater, container, false);

        binding.rvClientes.setLayoutManager(new LinearLayoutManager(getContext()));

        binding.fabNuevoCliente.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_clientes_a_nuevo));

        viewModel = new ViewModelProvider(this).get(ClientesViewModel.class);

        viewModel.getClientes().observe(getViewLifecycleOwner(), lista -> {
            binding.rvClientes.setAdapter(new ClientesAdapter(lista));
        });

        viewModel.getMensajeToast().observe(getViewLifecycleOwner(), mensaje -> {
            Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
        });

        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarClientes();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
