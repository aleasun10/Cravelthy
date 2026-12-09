package com.example.cravelthy.models;

import java.util.ArrayList;

public class Receta {

    private int id;
    private String nombre;
    private String categoria;
    private String tiempo;
    private String dificultad;
    private int imagen;
    private ArrayList<String> ingredientes;
    private ArrayList<String> pasos;
    private ArrayList<String> alergias;
    private boolean recomendada;
    private boolean esFavorita;

    public Receta(int id, String nombre, String categoria, String tiempo, String dificultad,
                  int imagen, ArrayList<String> ingredientes, ArrayList<String> pasos,
                  ArrayList<String> alergias, boolean recomendada, boolean esFavorita) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.tiempo = tiempo;
        this.dificultad = dificultad;
        this.imagen = imagen;
        this.ingredientes = ingredientes;
        this.pasos = pasos;
        this.alergias = alergias;
        this.recomendada = recomendada;
        this.esFavorita = esFavorita;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getTiempo() {
        return tiempo;
    }

    public String getDificultad() {
        return dificultad;
    }

    public int getImagen() {
        return imagen;
    }

    public ArrayList<String> getIngredientes() {
        return ingredientes;
    }

    public ArrayList<String> getPasos() {
        return pasos;
    }

    public ArrayList<String> getAlergias() {
        return alergias;
    }

    public boolean isRecomendada() {
        return recomendada;
    }

    public boolean isEsFavorita() {
        return esFavorita;
    }

    public void setEsFavorita(boolean esFavorita) {
        this.esFavorita = esFavorita;
    }
}