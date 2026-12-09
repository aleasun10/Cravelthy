package com.example.cravelthy.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cravelthy.R;
import com.example.cravelthy.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {

    private EditText etCorreoLogin, etPasswordLogin;
    private Button btnIniciarSesion;
    private TextView tvIrARegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etCorreoLogin = findViewById(R.id.etCorreoLogin);
        etPasswordLogin = findViewById(R.id.etPasswordLogin);
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        tvIrARegistro = findViewById(R.id.tvIrARegistro);

        tvIrARegistro.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegistroActivity.class);
            startActivity(intent);
        });

        btnIniciarSesion.setOnClickListener(v -> validarLogin());
    }

    private void validarLogin() {
        String correo = etCorreoLogin.getText().toString().trim();
        String password = etPasswordLogin.getText().toString().trim();

        if (correo.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Introduce correo y contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences preferences = getSharedPreferences("CravelthyPrefs", MODE_PRIVATE);

        String nombreGuardado = preferences.getString("nombre_" + correo, "");
        String passwordGuardada = preferences.getString("password_" + correo, "");

        if (nombreGuardado.isEmpty() || passwordGuardada.isEmpty()) {
            Toast.makeText(this, "No existe ningún usuario con ese correo", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(passwordGuardada)) {
            Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            return;
        }

        SessionManager.guardarUsuarioActual(this, correo);

        boolean alergiasConfiguradas = preferences.getBoolean("alergias_configuradas_" + correo, false);

        Intent intent;
        if (!alergiasConfiguradas) {
            intent = new Intent(LoginActivity.this, AlergiasActivity.class);
        } else {
            intent = new Intent(LoginActivity.this, MainActivity.class);
        }

        startActivity(intent);
        finish();
    }
}