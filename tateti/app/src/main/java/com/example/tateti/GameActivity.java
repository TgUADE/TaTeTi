package com.example.tateti;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class GameActivity extends AppCompatActivity {

    TextView txtTurno, txtMarcador;
    Button[][] celdas = new Button[3][3];
    Button btnNuevoJuego, btnVolver;

    Jugador jugador1, jugador2;
    Jugador jugadorActual;

    String[][] tablero;
    int movimientos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        String nombre1 = getIntent().getStringExtra("nombre1");
        String nombre2 = getIntent().getStringExtra("nombre2");

        jugador1 = new Jugador(nombre1, "X");
        jugador2 = new Jugador(nombre2, "O");
        jugadorActual = jugador1;

        txtTurno = findViewById(R.id.txtTurno);
        txtMarcador = findViewById(R.id.txtMarcador);

        celdas[0][0] = findViewById(R.id.btnCelda00);
        celdas[0][1] = findViewById(R.id.btnCelda01);
        celdas[0][2] = findViewById(R.id.btnCelda02);
        celdas[1][0] = findViewById(R.id.btnCelda10);
        celdas[1][1] = findViewById(R.id.btnCelda11);
        celdas[1][2] = findViewById(R.id.btnCelda12);
        celdas[2][0] = findViewById(R.id.btnCelda20);
        celdas[2][1] = findViewById(R.id.btnCelda21);
        celdas[2][2] = findViewById(R.id.btnCelda22);

        btnNuevoJuego = findViewById(R.id.btnNuevoJuego);
        btnVolver = findViewById(R.id.btnVolver);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                final int fila = i;
                final int col = j;
                celdas[i][j].setOnClickListener(v -> jugar(fila, col));
            }
        }

        btnNuevoJuego.setOnClickListener(v -> nuevaPartida());
        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(GameActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        reiniciarTablero();
        actualizarUI();
    }

    private void jugar(int fila, int col) {
        if (tablero[fila][col] != null) return;

        tablero[fila][col] = jugadorActual.getSimbolo();
        celdas[fila][col].setText(jugadorActual.getSimbolo());
        celdas[fila][col].setEnabled(false);
        movimientos++;

        if (verificarGanador()) {
            jugadorActual.sumarPunto();
            deshabilitarTablero();
            actualizarUI();
            Toast.makeText(this, "¡" + jugadorActual.getNombre() + " ganó!", Toast.LENGTH_LONG).show();
            return;
        }

        if (movimientos == 9) {
            actualizarUI();
            Toast.makeText(this, "¡Empate!", Toast.LENGTH_LONG).show();
            return;
        }

        jugadorActual = (jugadorActual == jugador1) ? jugador2 : jugador1;
        actualizarUI();
    }

    private boolean verificarGanador() {
        String s = jugadorActual.getSimbolo();

        for (int i = 0; i < 3; i++) {
            if (s.equals(tablero[i][0]) && s.equals(tablero[i][1]) && s.equals(tablero[i][2])) return true;
        }
        for (int j = 0; j < 3; j++) {
            if (s.equals(tablero[0][j]) && s.equals(tablero[1][j]) && s.equals(tablero[2][j])) return true;
        }
        if (s.equals(tablero[0][0]) && s.equals(tablero[1][1]) && s.equals(tablero[2][2])) return true;
        if (s.equals(tablero[0][2]) && s.equals(tablero[1][1]) && s.equals(tablero[2][0])) return true;

        return false;
    }

    private void reiniciarTablero() {
        tablero = new String[3][3];
        movimientos = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                celdas[i][j].setText("");
                celdas[i][j].setEnabled(true);
            }
        }
    }

    private void nuevaPartida() {
        jugadorActual = jugador1;
        reiniciarTablero();
        actualizarUI();
    }

    private void deshabilitarTablero() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                celdas[i][j].setEnabled(false);
    }

    private void actualizarUI() {
        txtTurno.setText("Turno: " + jugadorActual.getNombre() + " (" + jugadorActual.getSimbolo() + ")");
        txtMarcador.setText(jugador1.getNombre() + ": " + jugador1.getPuntaje()
                + "   |   " + jugador2.getNombre() + ": " + jugador2.getPuntaje());
    }
}
