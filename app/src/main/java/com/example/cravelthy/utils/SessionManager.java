package com.example.cravelthy.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREFS_NAME = "CravelthyPrefs";
    private static final String KEY_USUARIO_ACTUAL = "usuario_actual";

    public static void guardarUsuarioActual(Context context, String correo) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_USUARIO_ACTUAL, correo).apply();
    }

    public static String obtenerUsuarioActual(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_USUARIO_ACTUAL, "");
    }

    public static void cerrarSesion(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().remove(KEY_USUARIO_ACTUAL).apply();
    }
}