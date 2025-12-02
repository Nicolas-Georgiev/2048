package com.example.a2048game;


import android.graphics.Color;

/**
 * Clase que representa una celda del tablero 2048.
 * Contiene el valor y métodos auxiliares para estilo.
 */
public class Tile {
    private int value;

    public Tile() {
        this.value = 0;
    }

    public Tile(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public boolean isEmpty() {
        return value == 0;
    }

    /**
     * Devuelve un color según el valor de la celda.
     * Puedes personalizar la paleta para que se parezca al 2048 original.
     */
    public int getColor() {
        switch (value) {
            case 2: return Color.parseColor("#EEE4DA");
            case 4: return Color.parseColor("#EDE0C8");
            case 8: return Color.parseColor("#F2B179");
            case 16: return Color.parseColor("#F59563");
            case 32: return Color.parseColor("#F67C5F");
            case 64: return Color.parseColor("#F65E3B");
            case 128: return Color.parseColor("#EDCF72");
            case 256: return Color.parseColor("#EDCC61");
            case 512: return Color.parseColor("#EDC850");
            case 1024: return Color.parseColor("#EDC53F");
            case 2048: return Color.parseColor("#EDC22E");
            default: return Color.LTGRAY;
        }
    }

    /**
     * Devuelve el color del texto según el valor.
     */
    public int getTextColor() {
        if (value <= 4) return Color.BLACK;
        return Color.WHITE;
    }
}

