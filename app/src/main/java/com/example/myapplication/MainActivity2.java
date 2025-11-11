package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityMain2Binding;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMain2Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Configurar listeners para los botones
        binding.btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = binding.txtid.getText().toString();
                String nombre = binding.txtnombre.getText().toString();
                String apellido = binding.txtapellido.getText().toString();
                Toast.makeText(MainActivity2.this, "Guardando: " + nombre, Toast.LENGTH_SHORT).show();
                // Aquí va tu lógica para guardar los datos
            }
        });

        binding.btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity2.this, "Actualizando datos...", Toast.LENGTH_SHORT).show();
                // Aquí va tu lógica para actualizar
            }
        });

        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = binding.txtid.getText().toString();
                Toast.makeText(MainActivity2.this, "Buscando ID: " + id, Toast.LENGTH_SHORT).show();
                // Aquí va tu lógica para buscar
            }
        });

        binding.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = binding.txtid.getText().toString();
                Toast.makeText(MainActivity2.this, "Eliminando ID: " + id, Toast.LENGTH_SHORT).show();
                // Aquí va tu lógica para eliminar
            }
        });

        binding.btnListar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity2.this, "Listando registros...", Toast.LENGTH_SHORT).show();
                // Aquí va tu lógica para mostrar la lista de registros
            }
        });
    }
}
