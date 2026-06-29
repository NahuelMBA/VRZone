package com.example.vrzone.view.fragment;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.vrzone.databinding.FragmentNuevaReservaBinding;
import com.example.vrzone.model.Cliente;
import com.example.vrzone.model.Estacion;
import com.example.vrzone.model.Experiencia;
import com.example.vrzone.viewmodel.NuevaReservaViewModel;

import java.util.Calendar;

public class NuevaReservaFragment extends Fragment {

    private FragmentNuevaReservaBinding binding;
    private NuevaReservaViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNuevaReservaBinding.inflate(inflater, container, false);

        viewModel = new ViewModelProvider(this).get(NuevaReservaViewModel.class);

        viewModel.getClientes().observe(getViewLifecycleOwner(), lista -> {
            ArrayAdapter<Cliente> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, lista);
            binding.spCliente.setAdapter(adapter);
        });

        viewModel.getExperiencias().observe(getViewLifecycleOwner(), lista -> {
            ArrayAdapter<Experiencia> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, lista);
            binding.spExperiencia.setAdapter(adapter);
        });

        viewModel.getEstaciones().observe(getViewLifecycleOwner(), lista -> {
            ArrayAdapter<Estacion> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, lista);
            binding.spEstacion.setAdapter(adapter);
        });

        viewModel.getTurnos().observe(getViewLifecycleOwner(), lista -> {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, lista);
            binding.spTurno.setAdapter(adapter);
        });

        viewModel.getMensajeToast().observe(getViewLifecycleOwner(), mensaje -> {
            Toast.makeText(getContext(), mensaje, Toast.LENGTH_LONG).show();
        });

        viewModel.getReservaCreada().observe(getViewLifecycleOwner(), creada -> {
            if (creada) {
                Navigation.findNavController(requireView()).navigateUp();
            }
        });

        binding.spCliente.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Cliente cliente = (Cliente) parent.getItemAtPosition(position);
                if (cliente != null && cliente.getJugadores() != null) {
                    binding.etJugadores.setText(cliente.getJugadores());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        binding.etFecha.setOnClickListener(v -> mostrarCalendario());

        binding.btnVerTurnos.setOnClickListener(v -> viewModel.cargarTurnos(
                binding.etFecha.getText().toString(),
                (Estacion) binding.spEstacion.getSelectedItem()
        ));

        binding.btnReservar.setOnClickListener(v -> viewModel.crearReserva(
                (Cliente) binding.spCliente.getSelectedItem(),
                (Experiencia) binding.spExperiencia.getSelectedItem(),
                (Estacion) binding.spEstacion.getSelectedItem(),
                binding.etFecha.getText().toString(),
                (String) binding.spTurno.getSelectedItem(),
                binding.etJugadores.getText().toString()
        ));

        return binding.getRoot();
    }

    private void mostrarCalendario() {
        Calendar c = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(requireContext(), (view, anio, mes, dia) -> {
            String fecha = String.format("%04d-%02d-%02d", anio, mes + 1, dia);
            binding.etFecha.setText(fecha);
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarDatos();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
