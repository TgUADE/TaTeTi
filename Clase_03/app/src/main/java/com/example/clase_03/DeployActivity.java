package com.example.clase_03;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DeployActivity extends AppCompatActivity {

    private EditText txtMensaje;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deploy);
        String mensaje = getIntent().getStringExtra("usuario");
        txtMensaje = findViewById(R.id.editTextTextMultiLine);
        txtMensaje.setText(mensaje);

        Button btnVolver = findViewById(R.id.btnVolver);

        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(DeployActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

    }
}