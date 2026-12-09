package com.example.cravelthy.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cravelthy.R;

public class FiltrosActivity extends AppCompatActivity {

    private Spinner spinnerCategoria, spinnerDificultad;
    private CheckBox cbAptoMisAlergias;
    private Button btnAplicarFiltros;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filtros);

        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        spinnerDificultad = findViewById(R.id.spinnerDificultad);
        cbAptoMisAlergias = findViewById(R.id.cbAptoMisAlergias);
        btnAplicarFiltros = findViewById(R.id.btnAplicarFiltros);

        configurarSpinners();

        btnAplicarFiltros.setOnClickListener(v -> aplicarFiltros());
    }

    private void configurarSpinners() {
        String[] categorias = {"Todas", "Desayunos", "Almuerzos", "Cenas", "Snacks"};
        String[] dificultades = {"Todas", "Fácil", "Media", "Difícil"};

        ArrayAdapter<String> adapterCategorias = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );
        adapterCategorias.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoria.setAdapter(adapterCategorias);

        ArrayAdapter<String> adapterDificultades = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                dificultades
        );
        adapterDificultades.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDificultad.setAdapter(adapterDificultades);
    }

    private void aplicarFiltros() {
        String categoriaSeleccionada = spinnerCategoria.getSelectedItem().toString();
        String dificultadSeleccionada = spinnerDificultad.getSelectedItem().toString();
        boolean aptoMisAlergias = cbAptoMisAlergias.isChecked();

        Intent intent = new Intent(FiltrosActivity.this, ResultadosBusquedaActivity.class);
        intent.putExtra("tipo", "filtros");
        intent.putExtra("categoria_filtro", categoriaSeleccionada);
        intent.putExtra("dificultad_filtro", dificultadSeleccionada);
        intent.putExtra("apto_alergias", aptoMisAlergias);
        startActivity(intent);
        finish();
    }
}