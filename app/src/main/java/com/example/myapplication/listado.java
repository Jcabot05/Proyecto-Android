package com.example.myapplication;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class listado extends AppCompatActivity {

    private TableLayout tbListado;
    private Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listado);

        tbListado = findViewById(R.id.tblistado);
        btnRegresar = findViewById(R.id.btnregresar);

        // Configurar el listener para el botón Regresar
        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Cierra la actividad actual y regresa a la anterior
                finish();
            }
        });

        // Cargar los datos en la tabla
        cargarDatosEnTabla();
    }

    private void cargarDatosEnTabla() {
        FeedReaderDbHelper dbHelper = new FeedReaderDbHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // Añadir una fila de cabecera a la tabla
        TableRow cabecera = new TableRow(this);
        cabecera.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
        String[] columnas = {"ID", "Nombre", "Apellido"};
        for (String columna : columnas) {
            TextView tv = new TextView(this);
            tv.setText(columna);
            tv.setPadding(16, 16, 16, 16);
            tv.setTextAppearance(android.R.style.TextAppearance_Medium);
            tv.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            cabecera.addView(tv);
        }
        tbListado.addView(cabecera);

        Cursor cursor = null;
        try {
            cursor = db.query(FeedReaderContract.FeedEntry.nameTable, null, null, null, null, null, null);

            while (cursor.moveToNext()) {
                TableRow fila = new TableRow(this);

                String id = cursor.getString(cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry._ID));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column1));
                String apellido = cursor.getString(cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column2));

                String[] valores = {id, nombre, apellido};
                for (String valor : valores) {
                    TextView tv = new TextView(this);
                    tv.setText(valor);
                    tv.setPadding(16, 16, 16, 16);
                    tv.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    fila.addView(tv);
                }
                tbListado.addView(fila);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
    }
}
