package com.example.cravelthy.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cravelthy.R;

import java.util.HashSet;

public class RegistroActivity extends AppCompatActivity {

    private EditText etNombreRegistro, etCorreoRegistro, etPasswordRegistro, etConfirmarPasswordRegistro;
    private Button btnRegistrarse;
    private TextView tvVolverLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        etNombreRegistro = findViewById(R.id.etNombreRegistro);
        etCorreoRegistro = findViewById(R.id.etCorreoRegistro);
        etPasswordRegistro = findViewById(R.id.etPasswordRegistro);
        etConfirmarPasswordRegistro = findViewById(R.id.etConfirmarPasswordRegistro);
        btnRegistrarse = findViewById(R.id.btnRegistrarse);
        tvVolverLogin = findViewById(R.id.tvVolverLogin);

        tvVolverLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegistroActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        btnRegistrarse.setOnClickListener(v -> validarRegistro());
    }

    private void validarRegistro() {
        String nombre = etNombreRegistro.getText().toString().trim();
        String correo = etCorreoRegistro.getText().toString().trim();
        String password = etPasswordRegistro.getText().toString().trim();
        String confirmarPassword = etConfirmarPasswordRegistro.getText().toString().trim();

        if (nombre.isEmpty() || correo.isEmpty() || password.isEmpty() || confirmarPassword.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            Toast.makeText(this, "Introduce un correo válido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 6) {
            Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmarPassword)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences preferences = getSharedPreferences("CravelthyPrefs", MODE_PRIVATE);

        if (preferences.contains("password_" + correo)) {
            Toast.makeText(this, "Ya existe un usuario con ese correo", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = preferences.edit();

        editor.putString("nombre_" + correo, nombre);
        editor.putString("correo_" + correo, correo);
        editor.putString("password_" + correo, password);

        editor.putString("alergias_" + correo, "");
        editor.putBoolean("alergias_configuradas_" + correo, false);

        editor.putStringSet("favoritos_" + correo, new HashSet<>());

        editor.apply();

        Toast.makeText(this, "Registro completado correctamente", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(RegistroActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}