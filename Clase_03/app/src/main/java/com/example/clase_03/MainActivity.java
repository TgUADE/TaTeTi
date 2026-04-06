package com.example.clase_03;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText edtNombre, edtApellido, edtEmail, edtTelefono;
    Button btnAceptar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombre = findViewById(R.id.edtNombre);
        edtApellido = findViewById(R.id.edtApellido);
        edtEmail = findViewById(R.id.edtEmail);
        edtTelefono = findViewById(R.id.edtTelefono);
        btnAceptar = findViewById(R.id.btnAceptar);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnAceptar.setOnClickListener(v -> validarDatos());
        btnCancelar.setOnClickListener(v -> limpiarCampos());
    }

    private void validarDatos() {
        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String telefono = edtTelefono.getText().toString().trim();

        boolean valido = true;

        // Validación nombre
        if (nombre.isEmpty()) {
            edtNombre.setError("Ingrese su nombre");
            valido = false;
        }

        // Validación apellido
        if (apellido.isEmpty()) {
            edtApellido.setError("Ingrese su apellido");
            valido = false;
        }

        // Validación email
        if (email.isEmpty()) {
            edtEmail.setError("Ingrese un email");
            valido = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError("Email inválido");
            valido = false;
        }

        // Validación teléfono
        if (telefono.isEmpty()) {
            edtTelefono.setError("Ingrese su teléfono");
            valido = false;
        } else if (telefono.length() < 6) {
            edtTelefono.setError("Número demasiado corto");
            valido = false;
        }

        if (!valido) return;

        // Crear objeto usuario
        Usuario u = new Usuario(nombre, apellido, email, telefono);
        Intent siguiente = new Intent(MainActivity.this, DeployActivity.class);
        siguiente.putExtra("usuario", u.toString());
        Toast.makeText(this, "Datos válidos:\n\n" + u.toString(), Toast.LENGTH_LONG).show();
        startActivity(siguiente);
    }

    private void limpiarCampos() {
        edtNombre.setText("");
        edtApellido.setText("");
        edtEmail.setText("");
        edtTelefono.setText("");
    }
}