package com.example.tateti;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.airbnb.lottie.LottieAnimationView;
import android.os.Handler;

public class MainActivity extends AppCompatActivity {

    EditText edtNombre;
    Button comenzar;
    CheckBox cruces, circulos;
    LottieAnimationView loadingAnim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtNombre = findViewById(R.id.edtNombre);
        cruces = findViewById(R.id.Cruces);
        circulos = findViewById(R.id.Circulos);
        comenzar = findViewById(R.id.comenzar);
        loadingAnim = findViewById(R.id.loadingAnim);

        loadingAnim.setVisibility(View.GONE);

        cruces.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                circulos.setChecked(false);
            }
        });

        circulos.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                cruces.setChecked(false);
            }
        });

        comenzar.setOnClickListener(v -> {

            String nombre = edtNombre.getText().toString();
            boolean juegaConCruces = cruces.isChecked();

            if(nombre.isEmpty()){
                nombre = "Extraño";
            }

            if(!cruces.isChecked() && !circulos.isChecked()){
                juegaConCruces = true;
            }

            loadingAnim.setVisibility(View.VISIBLE);
            loadingAnim.playAnimation();
            comenzar.setEnabled(false);

            boolean finalJuegaConCruces = juegaConCruces;
            String finalNombre = nombre;

            new Handler().postDelayed(() -> {
                loadingAnim.cancelAnimation();
                loadingAnim.setVisibility(View.GONE);
                pasaje(finalNombre, finalJuegaConCruces);
            }, 2000);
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