package com.example.cravelthy.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.cravelthy.R;
import com.example.cravelthy.data.RecetasData;
import com.example.cravelthy.fragments.FavoritosFragment;
import com.example.cravelthy.fragments.InicioFragment;
import com.example.cravelthy.fragments.PerfilFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        RecetasData.cargarFavoritos(this);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        if (savedInstanceState == null) {
            cargarFragment(new InicioFragment());
            bottomNavigation.setSelectedItemId(R.id.nav_inicio);
        }

        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_inicio) {
                cargarFragment(new InicioFragment());
                return true;
            } else if (id == R.id.nav_favoritos) {
                cargarFragment(new FavoritosFragment());
                return true;
            } else if (id == R.id.nav_perfil) {
                cargarFragment(new PerfilFragment());
                return true;
            }

            return false;
        });
    }

    private void cargarFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}