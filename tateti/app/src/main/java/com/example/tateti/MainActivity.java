package com.example.tateti;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText edtJugador1, edtJugador2;
    Button btnJugar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtJugador1 = findViewById(R.id.edtJugador1);
        edtJugador2 = findViewById(R.id.edtJugador2);
        btnJugar = findViewById(R.id.btnJugar);

        btnJugar.setOnClickListener(v -> iniciarJuego());
    }

    private void iniciarJuego() {
        String nombre1 = edtJugador1.getText().toString().trim();
        String nombre2 = edtJugador2.getText().toString().trim();

        if (nombre1.isEmpty()) nombre1 = "Jugador 1";
        if (nombre2.isEmpty()) nombre2 = "Jugador 2";

        Intent intent = new Intent(MainActivity.this, GameActivity.class);
        intent.putExtra("nombre1", nombre1);
        intent.putExtra("nombre2", nombre2);
        startActivity(intent);
    }
}
