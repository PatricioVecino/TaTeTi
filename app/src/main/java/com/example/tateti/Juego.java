package com.example.tateti;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class Juego extends AppCompatActivity {

    Button[] botones = new Button[9];
    String[] tablero = new String[9];

    boolean turnoJugador = true;
    boolean juegoTerminado = false;
    String jugador, maquina;
    String nombreJugador;
    TextView turnoIndicador;
    Button buttonReiniciar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.juego);

        botones[0] = findViewById(R.id.button1);
        botones[1] = findViewById(R.id.button2);
        botones[2] = findViewById(R.id.button3);
        botones[3] = findViewById(R.id.button4);
        botones[4] = findViewById(R.id.button5);
        botones[5] = findViewById(R.id.button6);
        botones[6] = findViewById(R.id.button7);
        botones[7] = findViewById(R.id.button8);
        botones[8] = findViewById(R.id.button9);
        buttonReiniciar = findViewById(R.id.buttonReiniciar);
        turnoIndicador = findViewById(R.id.turnoIndicador);

        nombreJugador = getIntent().getStringExtra("nombre");
        Boolean juegaConCruces = getIntent().getBooleanExtra("simbolo", true);

        for(int i = 0 ; i < 9 ; i++){
            tablero[i] = "";
        }

        for(int i=0; i<9; i++){
            final int index = i;

            botones[i].setOnClickListener(v -> {
                if(tablero[index].equals("") && turnoJugador && !juegoTerminado){

                    tablero[index] = jugador;
                    botones[index].setText(jugador);


                    if(verificarGanador()){
                        mostrarResultado("Ganaste!");
                        juegoTerminado = true;
                        return;
                    }

                    if(hayEmpate()){
                        mostrarResultado("Empate");
                        juegoTerminado = true;
                        return;
                    }

                    turnoJugador = false;

                    turnoMaquina();
                }
            });
        }

        if(juegaConCruces){
            jugador = "X";
            maquina = "O";
        }else{
            jugador = "O";
            maquina = "X";
        }
        turnoIndicador.setText("Turno del jugador: " + nombreJugador);

        buttonReiniciar.setOnClickListener(v -> reiniciarJuego());

    }

    public void turnoMaquina(){
        if (juegoTerminado) return;

        turnoIndicador.setText("Turno de la máquina");

        new android.os.Handler().postDelayed(() -> {

            Random random = new Random();
            int posicion;

            do{
                posicion = random.nextInt(9);
            } while(!tablero[posicion].equals(""));

            tablero[posicion] = maquina;
            botones[posicion].setText(maquina);

            if(verificarGanador()){
                mostrarResultado("Perdiste!");
                juegoTerminado = true;
            } else if(hayEmpate()){
                mostrarResultado("Empate");
                juegoTerminado = true;
            }

            turnoJugador = true;
            turnoIndicador.setText("Turno de " + nombreJugador);

        }, 2000); // se agrega un delay para apreciar el "turno de la maquina"
    }

    public boolean verificarGanador(){
        int[][] combinaciones = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for(int[] combo : combinaciones){
            if(!tablero[combo[0]].equals("") &&
                    tablero[combo[0]].equals(tablero[combo[1]]) &&
                    tablero[combo[1]].equals(tablero[combo[2]])){
                return true;
            }
        }

        return false;
    }

    public boolean hayEmpate(){
        for(String casilla : tablero){
            if(casilla.equals("")){
                return false;
            }
        }
        return true;
    }

    public void reiniciarJuego(){
        for(int i=0; i<9; i++){
            tablero[i] = "";
            botones[i].setText("");
        }
        turnoJugador = true;
        juegoTerminado = false;
        turnoIndicador.setText("Turno del jugador: " + nombreJugador);
    }

    public void mostrarResultado(String mensaje){
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

}
