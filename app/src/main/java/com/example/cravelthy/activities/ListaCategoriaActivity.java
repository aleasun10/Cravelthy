package com.example.cravelthy.activities;

import android.content.Intent;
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

public class ListaCategoriaActivity extends AppCompatActivity {

    private TextView tvTituloListaCategoria, tvMensajeListaCategoria;
    private LinearLayout layoutListaCategoria;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_categoria);

        tvTituloListaCategoria = findViewById(R.id.tvTituloListaCategoria);
        tvMensajeListaCategoria = findViewById(R.id.tvMensajeListaCategoria);
        layoutListaCategoria = findViewById(R.id.layoutListaCategoria);

        String categoria = getIntent().getStringExtra("categoria");

        if (categoria == null || categoria.isEmpty()) {
            categoria = "Categoría";
        }

        tvTituloListaCategoria.setText(categoria);
        cargarRecetasCategoria(categoria);
    }

    private void cargarRecetasCategoria(String categoria) {
        layoutListaCategoria.removeAllViews();

        ArrayList<Receta> recetasCategoria = new ArrayList<>();
        for (Receta receta : RecetasData.obtenerRecetas()) {
            if (receta.getCategoria().equals(categoria)) {
                recetasCategoria.add(receta);
            }
        }

        if (recetasCategoria.isEmpty()) {
            tvMensajeListaCategoria.setVisibility(View.VISIBLE);
            return;
        }

        tvMensajeListaCategoria.setVisibility(View.GONE);

        for (Receta receta : recetasCategoria) {
            View item = LayoutInflater.from(this).inflate(R.layout.item_receta_vertical, layoutListaCategoria, false);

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

            layoutListaCategoria.addView(item);
        }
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