package com.example.myapplication;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.ArrayList;

public class DynamicTable {
    private TableLayout tabla;
    private Context contexto;
    private String[] cabecera;
    private ArrayList<String[]> datos;
    private TableRow fila;
    private TextView celda;

    public DynamicTable(TableLayout tabla, Context contexto) {
        this.tabla = tabla;
        this.contexto = contexto;
    }

    public void setCabecera(String[] cabecera) {
        this.cabecera = cabecera;
    }

    public void setDatos(ArrayList<String[]> datos) {
        this.datos = datos;
    }

    private void nuevaFila() {
        fila = new TableRow(contexto);
    }

    private void nuevaCelda() {
        celda = new TextView(contexto);
        celda.setGravity(Gravity.CENTER);
        celda.setPadding(8, 8, 8, 8);
    }

    public void crearCabecera() {
        nuevaFila();
        for (String titulo : cabecera) {
            // ** LA CORRECCIÓN CLAVE ESTÁ AQUÍ **
            // Se crea una NUEVA celda para cada título de la cabecera
            nuevaCelda();
            celda.setText(titulo);
            celda.setTextSize(16); // Tamaño ajustado para cabecera
            celda.setTypeface(null, Typeface.BOLD); // Texto en negrita
            celda.setBackgroundColor(Color.LTGRAY); // Un color de fondo más visible
            fila.addView(celda, parametrosCelda());
        }
        tabla.addView(fila);
    }

    public void crearFilas() {
        for (String[] datosfila : datos) {
            nuevaFila();
            for (String dato : datosfila) {
                nuevaCelda();
                celda.setText(dato);
                celda.setTextSize(14);
                fila.addView(celda, parametrosCelda());
            }
            tabla.addView(fila);
        }
    }

    private TableRow.LayoutParams parametrosCelda() {
        TableRow.LayoutParams parametros = new TableRow.LayoutParams();
        parametros.setMargins(1, 1, 1, 1);
        parametros.weight = 1;
        return parametros;
    }
}
