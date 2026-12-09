package com.example.cravelthy.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.example.cravelthy.R;
import com.example.cravelthy.activities.DetalleRecetaActivity;
import com.example.cravelthy.activities.FiltrosActivity;
import com.example.cravelthy.activities.ListaCategoriaActivity;
import com.example.cravelthy.activities.ListaRecomendadasActivity;
import com.example.cravelthy.activities.ResultadosBusquedaActivity;
import com.example.cravelthy.data.RecetasData;
import com.example.cravelthy.models.Receta;

import java.util.ArrayList;

public class InicioFragment extends Fragment {

    private EditText etBuscarInicio;
    private ImageButton btnFiltrosInicio;

    private TextView tvVerTodasRecomendadas;
    private TextView tvCategoriaActiva;
    private TextView tvVerMasCategoria;

    private AppCompatButton btnDesayunos, btnAlmuerzos, btnCenas, btnSnacks;

    private CardView cardRecomendada1, cardRecomendada2, cardCategoria1, cardCategoria2;

    private TextView tvTarjetaRecomendada1, tvTarjetaRecomendada2;
    private TextView tvMetaRecomendada1, tvMetaRecomendada2;
    private TextView tvTarjetaCategoria1, tvTarjetaCategoria2;
    private TextView tvMetaCategoria1, tvMetaCategoria2;

    private ImageView imgRecomendada1, imgRecomendada2, imgCategoria1, imgCategoria2;
    private ImageView ivAlergiaRecomendada1, ivAlergiaRecomendada2;
    private ImageView ivAlergiaCategoria1, ivAlergiaCategoria2;

    private ArrayList<Receta> listaRecetas;
    private ArrayList<Receta> recetasRecomendadas;
    private ArrayList<Receta> recetasCategoriaActual;

    private String categoriaSeleccionada = "Desayunos";

    public InicioFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View vista = inflater.inflate(R.layout.fragment_inicio, container, false);

        etBuscarInicio = vista.findViewById(R.id.etBuscarInicio);
        btnFiltrosInicio = vista.findViewById(R.id.btnFiltrosInicio);

        tvVerTodasRecomendadas = vista.findViewById(R.id.tvVerTodasRecomendadas);
        tvCategoriaActiva = vista.findViewById(R.id.tvCategoriaActiva);
        tvVerMasCategoria = vista.findViewById(R.id.tvVerMasCategoria);

        btnDesayunos = vista.findViewById(R.id.btnDesayunos);
        btnAlmuerzos = vista.findViewById(R.id.btnAlmuerzos);
        btnCenas = vista.findViewById(R.id.btnCenas);
        btnSnacks = vista.findViewById(R.id.btnSnacks);

        cardRecomendada1 = vista.findViewById(R.id.cardRecomendada1);
        cardRecomendada2 = vista.findViewById(R.id.cardRecomendada2);
        cardCategoria1 = vista.findViewById(R.id.cardCategoria1);
        cardCategoria2 = vista.findViewById(R.id.cardCategoria2);

        tvTarjetaRecomendada1 = vista.findViewById(R.id.tvTarjetaRecomendada1);
        tvTarjetaRecomendada2 = vista.findViewById(R.id.tvTarjetaRecomendada2);
        tvMetaRecomendada1 = vista.findViewById(R.id.tvMetaRecomendada1);
        tvMetaRecomendada2 = vista.findViewById(R.id.tvMetaRecomendada2);

        tvTarjetaCategoria1 = vista.findViewById(R.id.tvTarjetaCategoria1);
        tvTarjetaCategoria2 = vista.findViewById(R.id.tvTarjetaCategoria2);
        tvMetaCategoria1 = vista.findViewById(R.id.tvMetaCategoria1);
        tvMetaCategoria2 = vista.findViewById(R.id.tvMetaCategoria2);

        imgRecomendada1 = vista.findViewById(R.id.imgRecomendada1);
        imgRecomendada2 = vista.findViewById(R.id.imgRecomendada2);
        imgCategoria1 = vista.findViewById(R.id.imgCategoria1);
        imgCategoria2 = vista.findViewById(R.id.imgCategoria2);

        ivAlergiaRecomendada1 = vista.findViewById(R.id.ivAlergiaRecomendada1);
        ivAlergiaRecomendada2 = vista.findViewById(R.id.ivAlergiaRecomendada2);
        ivAlergiaCategoria1 = vista.findViewById(R.id.ivAlergiaCategoria1);
        ivAlergiaCategoria2 = vista.findViewById(R.id.ivAlergiaCategoria2);

        listaRecetas = RecetasData.obtenerRecetas();
        recetasRecomendadas = obtenerRecetasRecomendadas(listaRecetas);

        mostrarRecomendadas();
        mostrarCategoria(categoriaSeleccionada);
        actualizarBotonesCategoria();
        configurarBuscador();
        configurarClicks();

        btnDesayunos.setOnClickListener(v -> {
            categoriaSeleccionada = "Desayunos";
            mostrarCategoria(categoriaSeleccionada);
            actualizarBotonesCategoria();
        });

        btnAlmuerzos.setOnClickListener(v -> {
            categoriaSeleccionada = "Almuerzos";
            mostrarCategoria(categoriaSeleccionada);
            actualizarBotonesCategoria();
        });

        btnCenas.setOnClickListener(v -> {
            categoriaSeleccionada = "Cenas";
            mostrarCategoria(categoriaSeleccionada);
            actualizarBotonesCategoria();
        });

        btnSnacks.setOnClickListener(v -> {
            categoriaSeleccionada = "Snacks";
            mostrarCategoria(categoriaSeleccionada);
            actualizarBotonesCategoria();
        });

        btnFiltrosInicio.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), FiltrosActivity.class);
            startActivity(intent);
        });

        tvVerTodasRecomendadas.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ListaRecomendadasActivity.class);
            startActivity(intent);
        });

        tvVerMasCategoria.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ListaCategoriaActivity.class);
            intent.putExtra("categoria", categoriaSeleccionada);
            startActivity(intent);
        });

        return vista;
    }

    private void configurarBuscador() {
        etBuscarInicio.setOnEditorActionListener((v, actionId, event) -> {
            boolean esBuscar = actionId == EditorInfo.IME_ACTION_SEARCH
                    || actionId == EditorInfo.IME_ACTION_DONE
                    || (event != null
                    && event.getKeyCode() == KeyEvent.KEYCODE_ENTER
                    && event.getAction() == KeyEvent.ACTION_DOWN);

            if (esBuscar) {
                String textoBusqueda = etBuscarInicio.getText().toString().trim();

                if (!textoBusqueda.isEmpty()) {
                    Intent intent = new Intent(getActivity(), ResultadosBusquedaActivity.class);
                    intent.putExtra("tipo", "busqueda");
                    intent.putExtra("texto_busqueda", textoBusqueda);
                    startActivity(intent);
                }
                return true;
            }
            return false;
        });
    }

    private void configurarClicks() {
        cardRecomendada1.setOnClickListener(v -> {
            if (recetasRecomendadas.size() > 0) {
                abrirDetalle(recetasRecomendadas.get(0));
            }
        });

        cardRecomendada2.setOnClickListener(v -> {
            if (recetasRecomendadas.size() > 1) {
                abrirDetalle(recetasRecomendadas.get(1));
            }
        });

        cardCategoria1.setOnClickListener(v -> {
            if (recetasCategoriaActual.size() > 0) {
                abrirDetalle(recetasCategoriaActual.get(0));
            }
        });

        cardCategoria2.setOnClickListener(v -> {
            if (recetasCategoriaActual.size() > 1) {
                abrirDetalle(recetasCategoriaActual.get(1));
            }
        });
    }

    private ArrayList<Receta> obtenerRecetasRecomendadas(ArrayList<Receta> recetas) {
        ArrayList<Receta> recomendadas = new ArrayList<>();

        for (Receta receta : recetas) {
            if (receta.isRecomendada()) {
                recomendadas.add(receta);
            }
        }

        if (recomendadas.isEmpty()) {
            for (int i = 0; i < recetas.size() && i < 2; i++) {
                recomendadas.add(recetas.get(i));
            }
        }

        return recomendadas;
    }

    private void mostrarRecomendadas() {
        Receta receta1 = recetasRecomendadas.size() > 0 ? recetasRecomendadas.get(0) : null;
        Receta receta2 = recetasRecomendadas.size() > 1 ? recetasRecomendadas.get(1) : null;

        configurarTarjeta(cardRecomendada1, tvTarjetaRecomendada1, tvMetaRecomendada1, imgRecomendada1, ivAlergiaRecomendada1, receta1);
        configurarTarjeta(cardRecomendada2, tvTarjetaRecomendada2, tvMetaRecomendada2, imgRecomendada2, ivAlergiaRecomendada2, receta2);
    }

    private void mostrarCategoria(String categoria) {
        tvCategoriaActiva.setText(categoria);

        recetasCategoriaActual = new ArrayList<>();
        for (Receta receta : listaRecetas) {
            if (receta.getCategoria().equalsIgnoreCase(categoria)) {
                recetasCategoriaActual.add(receta);
            }
        }

        Receta receta1 = recetasCategoriaActual.size() > 0 ? recetasCategoriaActual.get(0) : null;
        Receta receta2 = recetasCategoriaActual.size() > 1 ? recetasCategoriaActual.get(1) : null;

        configurarTarjeta(cardCategoria1, tvTarjetaCategoria1, tvMetaCategoria1, imgCategoria1, ivAlergiaCategoria1, receta1);
        configurarTarjeta(cardCategoria2, tvTarjetaCategoria2, tvMetaCategoria2, imgCategoria2, ivAlergiaCategoria2, receta2);
    }

    private void configurarTarjeta(CardView card, TextView tvNombre, TextView tvMeta,
                                   ImageView ivImagen, ImageView ivAlergia, Receta receta) {

        if (receta == null) {
            card.setVisibility(View.GONE);
            return;
        }

        card.setVisibility(View.VISIBLE);

        tvNombre.setText(receta.getNombre());
        tvMeta.setText(receta.getDificultad() + " · " + receta.getTiempo());

        if (receta.getImagen() != 0) {
            ivImagen.setImageResource(receta.getImagen());
        } else {
            ivImagen.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        if (RecetasData.recetaCompatibleConAlergiasUsuario(requireContext(), receta)) {
            ivAlergia.setVisibility(View.GONE);
        } else {
            ivAlergia.setVisibility(View.VISIBLE);
        }
    }


    private void abrirDetalle(Receta receta) {
        Intent intent = new Intent(getActivity(), DetalleRecetaActivity.class);
        intent.putExtra("id", receta.getId());
        startActivity(intent);
    }

    private void actualizarBotonesCategoria() {
        btnDesayunos.setBackgroundResource(
                categoriaSeleccionada.equals("Desayunos") ? R.drawable.bg_chip_seleccionado : R.drawable.bg_chip_normal
        );
        btnAlmuerzos.setBackgroundResource(
                categoriaSeleccionada.equals("Almuerzos") ? R.drawable.bg_chip_seleccionado : R.drawable.bg_chip_normal
        );
        btnCenas.setBackgroundResource(
                categoriaSeleccionada.equals("Cenas") ? R.drawable.bg_chip_seleccionado : R.drawable.bg_chip_normal
        );
        btnSnacks.setBackgroundResource(
                categoriaSeleccionada.equals("Snacks") ? R.drawable.bg_chip_seleccionado : R.drawable.bg_chip_normal
        );

        btnDesayunos.setTextColor(getResources().getColor(
                categoriaSeleccionada.equals("Desayunos") ? R.color.blanco : R.color.verde_oscuro_logo
        ));
        btnAlmuerzos.setTextColor(getResources().getColor(
                categoriaSeleccionada.equals("Almuerzos") ? R.color.blanco : R.color.verde_oscuro_logo
        ));
        btnCenas.setTextColor(getResources().getColor(
                categoriaSeleccionada.equals("Cenas") ? R.color.blanco : R.color.verde_oscuro_logo
        ));
        btnSnacks.setTextColor(getResources().getColor(
                categoriaSeleccionada.equals("Snacks") ? R.color.blanco : R.color.verde_oscuro_logo
        ));
    }
}