package com.example.cravelthy.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cravelthy.R;
import com.example.cravelthy.data.RecetasData;
import com.example.cravelthy.models.Receta;

public class DetalleRecetaActivity extends AppCompatActivity {

    private TextView tvNombreDetalle;
    private TextView tvInfoDetalle;
    private TextView tvAlergiaDetalle;
    private TextView tvIngredientesDetalle;
    private TextView tvPasosDetalle;
    private TextView tvFavoritoTexto;

    private ImageView ivFavoritoDetalle;
    private ImageView ivImagenDetalle;
    private LinearLayout layoutFavorito;

    private Receta recetaActual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_receta);

        tvNombreDetalle = findViewById(R.id.tvNombreDetalle);
        tvInfoDetalle = findViewById(R.id.tvInfoDetalle);
        tvAlergiaDetalle = findViewById(R.id.tvAlergiaDetalle);
        tvIngredientesDetalle = findViewById(R.id.tvIngredientesDetalle);
        tvPasosDetalle = findViewById(R.id.tvPasosDetalle);
        tvFavoritoTexto = findViewById(R.id.tvFavoritoTexto);
        ivFavoritoDetalle = findViewById(R.id.ivFavoritoDetalle);
        ivImagenDetalle = findViewById(R.id.ivImagenDetalle);
        layoutFavorito = findViewById(R.id.layoutFavorito);

        int idReceta = getIntent().getIntExtra("id", -1);

        if (idReceta != -1) {
            recetaActual = RecetasData.buscarRecetaPorId(idReceta);
        }

        if (recetaActual == null) {
            Toast.makeText(this, "No se pudo cargar la receta", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        cargarDatosReceta();
        actualizarEstadoFavorito();

        layoutFavorito.setOnClickListener(v -> {
            recetaActual.setEsFavorita(!recetaActual.isEsFavorita());
            RecetasData.guardarFavoritos(this);
            actualizarEstadoFavorito();

            if (recetaActual.isEsFavorita()) {
                Toast.makeText(this, "Receta añadida a favoritos", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Receta eliminada de favoritos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarDatosReceta() {
        tvNombreDetalle.setText(recetaActual.getNombre());
        tvInfoDetalle.setText(
                recetaActual.getCategoria() + " · " +
                        recetaActual.getTiempo() + " · " +
                        recetaActual.getDificultad()
        );

        if (recetaActual.getImagen() != 0) {
            ivImagenDetalle.setImageResource(recetaActual.getImagen());
        } else {
            ivImagenDetalle.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        if (!RecetasData.recetaCompatibleConAlergiasUsuario(this, recetaActual)) {
            String alergiasTexto = TextUtils.join(", ", recetaActual.getAlergias());
            tvAlergiaDetalle.setVisibility(View.VISIBLE);
            tvAlergiaDetalle.setText("Contiene: " + alergiasTexto);
        } else {
            tvAlergiaDetalle.setVisibility(View.GONE);
        }

        if (recetaActual.getIngredientes() != null && !recetaActual.getIngredientes().isEmpty()) {
            StringBuilder ingredientesTexto = new StringBuilder();
            for (String ingrediente : recetaActual.getIngredientes()) {
                ingredientesTexto.append("• ").append(ingrediente).append("\n");
            }
            tvIngredientesDetalle.setText(ingredientesTexto.toString().trim());
        }

        if (recetaActual.getPasos() != null && !recetaActual.getPasos().isEmpty()) {
            StringBuilder pasosTexto = new StringBuilder();
            for (int i = 0; i < recetaActual.getPasos().size(); i++) {
                pasosTexto.append(i + 1).append(". ")
                        .append(recetaActual.getPasos().get(i))
                        .append("\n");
            }
            tvPasosDetalle.setText(pasosTexto.toString().trim());
        }
    }

    private void actualizarEstadoFavorito() {
        if (recetaActual.isEsFavorita()) {
            ivFavoritoDetalle.setImageResource(R.drawable.ic_bookmark_fill);
            tvFavoritoTexto.setText("Quitar de favoritos");
        } else {
            ivFavoritoDetalle.setImageResource(R.drawable.ic_bookmark_border);
            tvFavoritoTexto.setText("Añadir a favoritos");
        }
    }
}