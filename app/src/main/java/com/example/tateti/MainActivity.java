package com.example.tateti;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtNombre;
    Button comenzar;
    CheckBox cruces, circulos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtNombre = findViewById(R.id.edtNombre);
        cruces = findViewById(R.id.Cruces);
        circulos = findViewById(R.id.Circulos);
        comenzar = findViewById(R.id.comenzar);


        comenzar.setOnClickListener(v -> {

            String nombre = edtNombre.getText().toString();
            boolean juegaConCruces = cruces.isChecked();

            if(nombre.isEmpty()){
                nombre = "Extraño";
            }

            if(!cruces.isChecked() && !circulos.isChecked()){
                juegaConCruces = true;
            }

            pasaje(nombre,juegaConCruces);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void pasaje(String nombre, boolean juegaConCruces){
        Intent pasaje = new Intent(MainActivity.this, Juego.class);
        pasaje.putExtra("nombre", nombre);
        pasaje.putExtra("simbolo", juegaConCruces);

        startActivity(pasaje);

    }
}