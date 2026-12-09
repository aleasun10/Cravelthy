package com.example.cravelthy.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import com.example.cravelthy.R;
import com.example.cravelthy.activities.AlergiasActivity;
import com.example.cravelthy.activities.LoginActivity;
import com.example.cravelthy.utils.SessionManager;

public class PerfilFragment extends Fragment {

    private TextView tvNombrePerfil, tvCorreoPerfil, tvAlergiasPerfil;
    private AppCompatButton btnCerrarSesion;
    private ImageView ivEditarAlergias;

    public PerfilFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View vista = inflater.inflate(R.layout.fragment_perfil, container, false);

        tvNombrePerfil = vista.findViewById(R.id.tvNombrePerfil);
        tvCorreoPerfil = vista.findViewById(R.id.tvCorreoPerfil);
        tvAlergiasPerfil = vista.findViewById(R.id.tvAlergiasPerfil);
        btnCerrarSesion = vista.findViewById(R.id.btnCerrarSesion);
        ivEditarAlergias = vista.findViewById(R.id.ivEditarAlergias);

        String correoActual = SessionManager.obtenerUsuarioActual(requireContext());
        SharedPreferences preferences = requireActivity().getSharedPreferences("CravelthyPrefs", requireActivity().MODE_PRIVATE);

        String nombre = preferences.getString("nombre_" + correoActual, "Usuario Cravelthy");
        String correo = preferences.getString("correo_" + correoActual, correoActual);
        String alergias = preferences.getString("alergias_" + correoActual, "");

        tvNombrePerfil.setText(nombre);
        tvCorreoPerfil.setText(correo);

        if (alergias.isEmpty()) {
            tvAlergiasPerfil.setText("Sin alergias configuradas");
        } else {
            String alergiasFormateadas = "• " + alergias.replace(", ", "\n• ");
            tvAlergiasPerfil.setText(alergiasFormateadas);
        }

        ivEditarAlergias.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), AlergiasActivity.class);
            startActivity(intent);
        });

        btnCerrarSesion.setOnClickListener(v -> {
            SessionManager.cerrarSesion(requireContext());

            Intent intent = new Intent(requireContext(), LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            requireActivity().finish();
        });

        return vista;
    }
}