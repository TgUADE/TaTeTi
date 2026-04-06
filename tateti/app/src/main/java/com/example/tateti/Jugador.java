package com.example.tateti;

public class Jugador {

    private String nombre;
    private String simbolo;
    private int puntaje;

    public Jugador(String nombre, String simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
        this.puntaje = 0;
    }

    public String getNombre() { return nombre; }
    public String getSimbolo() { return simbolo; }
    public int getPuntaje() { return puntaje; }

    public void sumarPunto() { puntaje++; }
    public void resetPuntaje() { puntaje = 0; }
}
