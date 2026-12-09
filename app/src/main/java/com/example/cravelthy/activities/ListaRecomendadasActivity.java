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

public class ListaRecomendadasActivity extends AppCompatActivity {

    private TextView tvMensajeListaRecomendadas;
    private LinearLayout layoutListaRecomendadas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_recomendadas);

        tvMensajeListaRecomendadas = findViewById(R.id.tvMensajeListaRecomendadas);
        layoutListaRecomendadas = findViewById(R.id.layoutListaRecomendadas);

        cargarRecomendadas();
    }

    private void cargarRecomendadas() {
        layoutListaRecomendadas.removeAllViews();

        ArrayList<Receta> recomendadas = new ArrayList<>();
        for (Receta receta : RecetasData.obtenerRecetas()) {
            if (receta.isRecomendada()) {
                recomendadas.add(receta);
            }
        }

        if (recomendadas.isEmpty()) {
            tvMensajeListaRecomendadas.setVisibility(View.VISIBLE);
            return;
        }

        tvMensajeListaRecomendadas.setVisibility(View.GONE);

        for (Receta receta : recomendadas) {
            View item = LayoutInflater.from(this).inflate(R.layout.item_receta_vertical, layoutListaRecomendadas, false);

            TextView tvNombre = item.findViewById(R.id.tvNombreItemVertical);
            TextView tvMeta = item.findViewById(R.id.tvMetaItemVertical);
            ImageView ivImagen = item.findViewById(R.id.ivImagenItemVertical);
            ImageView ivAlergia = item.findViewById(R.id.ivAlergiaItemVertical);


            tvNombre.setText(receta.getNombre());
            tvMeta.setText(receta.getDificultad() + "   ·   " + receta.getTiempo());
            ivImagen.setImageResource(receta.getImagen());

            if (RecetasData.recetaCompatibleConAlergiasUsuario(this, receta)) {
                ivAlergia.setVisibility(View.GONE);
            } else {
                ivAlergia.setVisibility(View.VISIBLE);
            }

            item.setOnClickListener(v -> abrirDetalle(receta));

            layoutListaRecomendadas.addView(item);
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