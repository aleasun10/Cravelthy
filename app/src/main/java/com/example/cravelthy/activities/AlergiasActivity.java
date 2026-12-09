package com.example.cravelthy.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cravelthy.R;
import com.example.cravelthy.utils.SessionManager;

public class AlergiasActivity extends AppCompatActivity {

    private CheckBox cbGluten, cbLactosa, cbHuevo, cbFrutosSecos, cbMarisco;
    private Button btnGuardarAlergias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alergias);

        cbGluten = findViewById(R.id.cbGluten);
        cbLactosa = findViewById(R.id.cbLactosa);
        cbHuevo = findViewById(R.id.cbHuevo);
        cbFrutosSecos = findViewById(R.id.cbFrutosSecos);
        cbMarisco = findViewById(R.id.cbMarisco);
        btnGuardarAlergias = findViewById(R.id.btnGuardarAlergias);

        cargarAlergiasActuales();

        btnGuardarAlergias.setOnClickListener(v -> guardarAlergias());
    }

    private void cargarAlergiasActuales() {
        String correoActual = SessionManager.obtenerUsuarioActual(this);
        SharedPreferences preferences = getSharedPreferences("CravelthyPrefs", MODE_PRIVATE);
        String alergiasGuardadas = preferences.getString("alergias_" + correoActual, "");

        if (alergiasGuardadas.contains("Gluten")) cbGluten.setChecked(true);
        if (alergiasGuardadas.contains("Lactosa")) cbLactosa.setChecked(true);
        if (alergiasGuardadas.contains("Huevo")) cbHuevo.setChecked(true);
        if (alergiasGuardadas.contains("Frutos secos")) cbFrutosSecos.setChecked(true);
        if (alergiasGuardadas.contains("Marisco")) cbMarisco.setChecked(true);
    }

    private void guardarAlergias() {
        String correoActual = SessionManager.obtenerUsuarioActual(this);

        if (correoActual == null || correoActual.trim().isEmpty()) {
            Toast.makeText(this, "No se ha encontrado el usuario actual", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(AlergiasActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        StringBuilder alergiasSeleccionadas = new StringBuilder();

        if (cbGluten.isChecked()) alergiasSeleccionadas.append("Gluten, ");
        if (cbLactosa.isChecked()) alergiasSeleccionadas.append("Lactosa, ");
        if (cbHuevo.isChecked()) alergiasSeleccionadas.append("Huevo, ");
        if (cbFrutosSecos.isChecked()) alergiasSeleccionadas.append("Frutos secos, ");
        if (cbMarisco.isChecked()) alergiasSeleccionadas.append("Marisco, ");

        String alergiasFinal = alergiasSeleccionadas.toString().trim();

        if (alergiasFinal.endsWith(",")) {
            alergiasFinal = alergiasFinal.substring(0, alergiasFinal.length() - 1).trim();
        }

        SharedPreferences preferences = getSharedPreferences("CravelthyPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("alergias_" + correoActual, alergiasFinal);
        editor.putBoolean("alergias_configuradas_" + correoActual, true);
        editor.apply();

        Toast.makeText(this, "Alergias guardadas correctamente", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(AlergiasActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}