package com.example.cravelthy.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.cravelthy.R;
import com.example.cravelthy.activities.DetalleRecetaActivity;
import com.example.cravelthy.data.RecetasData;
import com.example.cravelthy.models.Receta;

import java.util.ArrayList;
import java.util.Locale;

public class FavoritosFragment extends Fragment {

    private TextView tvMensajeFavoritos;
    private LinearLayout layoutListaFavoritos;
    private EditText etBuscarFavoritos;

    private Button btnTodosFavoritos;
    private Button btnDesayunosFavoritos;
    private Button btnAlmuerzosFavoritos;
    private Button btnCenasFavoritos;
    private Button btnSnacksFavoritos;

    private String categoriaActiva = "Todos";
    private String textoBusqueda = "";

    public FavoritosFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View vista = inflater.inflate(R.layout.fragment_favoritos, container, false);

        // Si en tu XML el id es tvMensajeFavoritosVacio, cambia esta línea por ese id.
        tvMensajeFavoritos = vista.findViewById(R.id.tvMensajeFavoritosVacio);
        layoutListaFavoritos = vista.findViewById(R.id.layoutListaFavoritos);
        etBuscarFavoritos = vista.findViewById(R.id.etBuscarFavoritos);

        btnTodosFavoritos = vista.findViewById(R.id.btnTodosFavoritos);
        btnDesayunosFavoritos = vista.findViewById(R.id.btnDesayunosFavoritos);
        btnAlmuerzosFavoritos = vista.findViewById(R.id.btnAlmuerzosFavoritos);
        btnCenasFavoritos = vista.findViewById(R.id.btnCenasFavoritos);
        btnSnacksFavoritos = vista.findViewById(R.id.btnSnacksFavoritos);

        btnTodosFavoritos.setOnClickListener(v -> {
            categoriaActiva = "Todos";
            actualizarChips();
            cargarFavoritos();
        });

        btnDesayunosFavoritos.setOnClickListener(v -> {
            categoriaActiva = "Desayunos";
            actualizarChips();
            cargarFavoritos();
        });

        btnAlmuerzosFavoritos.setOnClickListener(v -> {
            categoriaActiva = "Almuerzos";
            actualizarChips();
            cargarFavoritos();
        });

        btnCenasFavoritos.setOnClickListener(v -> {
            categoriaActiva = "Cenas";
            actualizarChips();
            cargarFavoritos();
        });

        btnSnacksFavoritos.setOnClickListener(v -> {
            categoriaActiva = "Snacks";
            actualizarChips();
            cargarFavoritos();
        });

        etBuscarFavoritos.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                textoBusqueda = s.toString().trim().toLowerCase(Locale.ROOT);
                cargarFavoritos();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        actualizarChips();
        cargarFavoritos();

        return vista;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getView() != null) {
            actualizarChips();
            cargarFavoritos();
        }
    }

    private void cargarFavoritos() {
        if (layoutListaFavoritos == null || tvMensajeFavoritos == null || getContext() == null) {
            return;
        }

        layoutListaFavoritos.removeAllViews();

        ArrayList<Receta> favoritasFiltradas = new ArrayList<>();

        for (Receta receta : RecetasData.obtenerRecetas()) {
            if (!receta.isEsFavorita()) {
                continue;
            }

            boolean coincideCategoria = categoriaActiva.equals("Todos")
                    || receta.getCategoria().equalsIgnoreCase(categoriaActiva);

            boolean coincideBusqueda = textoBusqueda.isEmpty()
                    || coincideConBusqueda(receta, textoBusqueda);

            if (coincideCategoria && coincideBusqueda) {
                favoritasFiltradas.add(receta);
            }
        }

        if (favoritasFiltradas.isEmpty()) {
            if (!textoBusqueda.isEmpty()) {
                tvMensajeFavoritos.setText("No se encontraron favoritos con esos criterios");
            } else if (categoriaActiva.equals("Todos")) {
                tvMensajeFavoritos.setText("Todavía no has guardado recetas");
            } else {
                tvMensajeFavoritos.setText("No tienes favoritos en esta categoría");
            }
            tvMensajeFavoritos.setVisibility(View.VISIBLE);
            return;
        }

        tvMensajeFavoritos.setVisibility(View.GONE);

        for (Receta receta : favoritasFiltradas) {
            View item = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_receta_vertical, layoutListaFavoritos, false);

            TextView tvNombre = item.findViewById(R.id.tvNombreItemVertical);
            TextView tvMeta = item.findViewById(R.id.tvMetaItemVertical);
            ImageView ivImagen = item.findViewById(R.id.ivImagenItemVertical);
            ImageView ivAlergia = item.findViewById(R.id.ivAlergiaItemVertical);

            tvNombre.setText(receta.getNombre());
            tvMeta.setText(receta.getDificultad() + " · " + receta.getTiempo());
            ivImagen.setImageResource(receta.getImagen());

            if (RecetasData.recetaCompatibleConAlergiasUsuario(requireContext(), receta)) {
                ivAlergia.setVisibility(View.GONE);
            } else {
                ivAlergia.setVisibility(View.VISIBLE);
            }

            if (receta.getImagen() != 0) {
                ivImagen.setImageResource(receta.getImagen());
            } else {
                ivImagen.setImageResource(android.R.drawable.ic_menu_gallery);
            }

            item.setOnClickListener(v -> abrirDetalle(receta));

            layoutListaFavoritos.addView(item);
        }
    }

    private boolean coincideConBusqueda(Receta receta, String texto) {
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

    private void actualizarChips() {
        btnTodosFavoritos.setBackgroundResource(R.drawable.bg_chip_normal);
        btnDesayunosFavoritos.setBackgroundResource(R.drawable.bg_chip_normal);
        btnAlmuerzosFavoritos.setBackgroundResource(R.drawable.bg_chip_normal);
        btnCenasFavoritos.setBackgroundResource(R.drawable.bg_chip_normal);
        btnSnacksFavoritos.setBackgroundResource(R.drawable.bg_chip_normal);

        btnTodosFavoritos.setTextColor(getResources().getColor(R.color.verde_oscuro_logo));
        btnDesayunosFavoritos.setTextColor(getResources().getColor(R.color.verde_oscuro_logo));
        btnAlmuerzosFavoritos.setTextColor(getResources().getColor(R.color.verde_oscuro_logo));
        btnCenasFavoritos.setTextColor(getResources().getColor(R.color.verde_oscuro_logo));
        btnSnacksFavoritos.setTextColor(getResources().getColor(R.color.verde_oscuro_logo));

        switch (categoriaActiva) {
            case "Todos":
                btnTodosFavoritos.setBackgroundResource(R.drawable.bg_chip_seleccionado);
                btnTodosFavoritos.setTextColor(getResources().getColor(R.color.blanco));
                break;

            case "Desayunos":
                btnDesayunosFavoritos.setBackgroundResource(R.drawable.bg_chip_seleccionado);
                btnDesayunosFavoritos.setTextColor(getResources().getColor(R.color.blanco));
                break;

            case "Almuerzos":
                btnAlmuerzosFavoritos.setBackgroundResource(R.drawable.bg_chip_seleccionado);
                btnAlmuerzosFavoritos.setTextColor(getResources().getColor(R.color.blanco));
                break;

            case "Cenas":
                btnCenasFavoritos.setBackgroundResource(R.drawable.bg_chip_seleccionado);
                btnCenasFavoritos.setTextColor(getResources().getColor(R.color.blanco));
                break;

            case "Snacks":
                btnSnacksFavoritos.setBackgroundResource(R.drawable.bg_chip_seleccionado);
                btnSnacksFavoritos.setTextColor(getResources().getColor(R.color.blanco));
                break;
        }
    }

    private void abrirDetalle(Receta receta) {
        Intent intent = new Intent(requireContext(), DetalleRecetaActivity.class);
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