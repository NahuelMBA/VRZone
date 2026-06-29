package com.example.vrzone.view.fragment;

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

import com.example.vrzone.databinding.FragmentNuevoClienteBinding;
import com.example.vrzone.viewmodel.NuevoClienteViewModel;

public class NuevoClienteFragment extends Fragment {

    private FragmentNuevoClienteBinding binding;
    private NuevoClienteViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNuevoClienteBinding.inflate(inflater, container, false);

        viewModel = new ViewModelProvider(this).get(NuevoClienteViewModel.class);

        viewModel.getMensajeToast().observe(getViewLifecycleOwner(), mensaje -> {
            Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
        });

        viewModel.getGuardadoExitoso().observe(getViewLifecycleOwner(), exitoso -> {
            if (exitoso) {
                Navigation.findNavController(requireView()).navigateUp();
            }
        });

        binding.btnGuardarCliente.setOnClickListener(v -> viewModel.guardarCliente(
                binding.etNombre.getText().toString(),
                binding.etApellido.getText().toString(),
                binding.etDni.getText().toString(),
                binding.etEmail.getText().toString(),
                binding.etTelefono.getText().toString(),
                binding.etCantidadPersonas.getText().toString(),
                binding.etJugadores.getText().toString()
        ));

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
