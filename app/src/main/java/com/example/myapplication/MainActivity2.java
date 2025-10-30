package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.databinding.ActivityMain2Binding;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMain2Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Ahora puedes añadir listeners a los botones de tu formulario
        binding.btnguardar.setOnClickListener(view -> {
            // Lógica para el botón guardar
            String nombre = binding.etNombre.getText().toString();
            String apellido = binding.etApellido.getText().toString();
            // ... hacer algo con los datos
        });

        binding.btnlist.setOnClickListener(view -> {
            // Lógica para el botón refrescar
        });
    }
}
