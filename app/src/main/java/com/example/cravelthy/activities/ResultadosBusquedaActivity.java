package com.example.cravelthy.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cravelthy.R;
import com.example.cravelthy.data.RecetasData;
import com.example.cravelthy.models.Receta;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ResultadosBusquedaActivity extends AppCompatActivity {

    private TextView tvSubtituloResultados, tvMensajeSinResultados;
    private LinearLayout layoutListaResultados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados_busqueda);

        tvSubtituloResultados = findViewById(R.id.tvSubtituloResultados);
        tvMensajeSinResultados = findViewById(R.id.tvMensajeSinResultados);
        layoutListaResultados = findViewById(R.id.layoutListaResultados);

        String tipo = getIntent().getStringExtra("tipo");

        if ("busqueda".equals(tipo)) {
            String textoBusqueda = getIntent().getStringExtra("texto_busqueda");
            if (textoBusqueda != null) {
                tvSubtituloResultados.setText("Resultados para: " + textoBusqueda);
                cargarResultadosBusqueda(textoBusqueda);
            }
        } else if ("filtros".equals(tipo)) {
            String categoriaFiltro = getIntent().getStringExtra("categoria_filtro");
            String dificultadFiltro = getIntent().getStringExtra("dificultad_filtro");
            boolean aptoAlergias = getIntent().getBooleanExtra("apto_alergias", false);

            tvSubtituloResultados.setText("Resultados filtrados");
            cargarResultadosFiltros(categoriaFiltro, dificultadFiltro, aptoAlergias);
        }
    }

    private void cargarResultadosBusqueda(String textoBusqueda) {
        layoutListaResultados.removeAllViews();

        ArrayList<Receta> resultados = new ArrayList<>();
        String texto = textoBusqueda.toLowerCase(Locale.ROOT).trim();

        for (Receta receta : RecetasData.obtenerRecetas()) {
            if (coincideBusqueda(receta, texto)) {
                resultados.add(receta);
            }
        }

        mostrarResultados(resultados);
    }

    private void cargarResultadosFiltros(String categoriaFiltro, String dificultadFiltro, boolean aptoAlergias) {
        layoutListaResultados.removeAllViews();

        ArrayList<Receta> resultados = new ArrayList<>();
        List<String> alergiasUsuario = obtenerAlergiasUsuario();

        for (Receta receta : RecetasData.obtenerRecetas()) {
            boolean coincideCategoria = categoriaFiltro == null || categoriaFiltro.equals("Todas")
                    || receta.getCategoria().equals(categoriaFiltro);

            boolean coincideDificultad = dificultadFiltro == null || dificultadFiltro.equals("Todas")
                    || receta.getDificultad().equals(dificultadFiltro);

            boolean compatibleAlergias = !aptoAlergias || !tieneAlergiaUsuario(receta, alergiasUsuario);

            if (coincideCategoria && coincideDificultad && compatibleAlergias) {
                resultados.add(receta);
            }
        }

        mostrarResultados(resultados);
    }

    private void mostrarResultados(ArrayList<Receta> resultados) {
        if (resultados.isEmpty()) {
            tvMensajeSinResultados.setVisibility(View.VISIBLE);
            return;
        }

        tvMensajeSinResultados.setVisibility(View.GONE);

        for (Receta receta : resultados) {
            View item = LayoutInflater.from(this).inflate(R.layout.item_receta_vertical, layoutListaResultados, false);

            TextView tvNombre = item.findViewById(R.id.tvNombreItemVertical);
            TextView tvMeta = item.findViewById(R.id.tvMetaItemVertical);
            ImageView ivImagen = item.findViewById(R.id.ivImagenItemVertical);
            ImageView ivAlergia = item.findViewById(R.id.ivAlergiaItemVertical);

            tvNombre.setText(receta.getNombre());
            tvMeta.setText(receta.getDificultad() + " · " + receta.getTiempo());
            ivImagen.setImageResource(receta.getImagen());

            if (RecetasData.recetaCompatibleConAlergiasUsuario(this, receta)) {
                ivAlergia.setVisibility(View.GONE);
            } else {
                ivAlergia.setVisibility(View.VISIBLE);
            }

            item.setOnClickListener(v -> abrirDetalle(receta));

            layoutListaResultados.addView(item);
        }
    }

    private boolean coincideBusqueda(Receta receta, String texto) {
        if (receta.getNombre().toLowerCase(Locale.ROOT).contains(texto)) {
            return true;
        }

        for (String ingrediente : receta.getIngredientes()) {
            if (ingrediente.toLowerCase(Locale.ROOT).contains(texto)) {
                return true;
            }
        }

        return false;
    }

    private List<String> obtenerAlergiasUsuario() {
        SharedPreferences preferences = getSharedPreferences("CravelthyPrefs", MODE_PRIVATE);
        String alergiasGuardadas = preferences.getString("alergias_usuario", "").trim();

        ArrayList<String> alergias = new ArrayList<>();

        if (!alergiasGuardadas.isEmpty()) {
            String[] partes = alergiasGuardadas.split(",");
            for (String parte : partes) {
                alergias.add(parte.trim().toLowerCase(Locale.ROOT));
            }
        }

        return alergias;
    }

    private boolean tieneAlergiaUsuario(Receta receta, List<String> alergiasUsuario) {
        for (String alergiaReceta : receta.getAlergias()) {
            if (alergiasUsuario.contains(alergiaReceta.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }

    private void abrirDetalle(Receta receta) {
        Intent intent = new Intent(this, DetalleRecetaActivity.class);
        intent.putExtra("id", receta.getId());
        intent.putExtra("nombre", receta.getNombre());
        intent.putExtra("categoria", receta.getCategoria());
        intent.putExtra("tiempo", receta.getTiempo());
        intent.putExtra("dificultad", receta.getDificultad());
        intent.putStringArrayListExtra("ingredientes", receta.getIngredientes());
        intent.putStringArrayListExtra("pasos", receta.getPasos());
        intent.putStringArrayListExtra("alergias", receta.getAlergias());
        startActivity(intent);
    }
}