package com.example.crud_lmr;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.crud_lmr.database.AppDatabase;
import com.example.crud_lmr.model.Producto;

public class MainActivity extends AppCompatActivity {

    EditText etNombre, etPrecio;
    Button btnGuardar, btnConsultar;
    TextView txtResultado;

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etPrecio = findViewById(R.id.etPrecio);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnConsultar = findViewById(R.id.btnConsultar);
        txtResultado = findViewById(R.id.txtResultado);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "productos_db"
        ).allowMainThreadQueries().build();

        btnGuardar.setOnClickListener(v -> {

            String nombre = etNombre.getText().toString();
            String precioTexto = etPrecio.getText().toString();

            if (!nombre.isEmpty() && !precioTexto.isEmpty()) {

                double precio = Double.parseDouble(precioTexto);

                Producto producto = new Producto(nombre, precio);

                db.productoDao().insertar(producto);

                txtResultado.setText("Producto guardado correctamente");

                etNombre.setText("");
                etPrecio.setText("");
            }
        });

        btnConsultar.setOnClickListener(v -> {

            StringBuilder datos = new StringBuilder();

            for (Producto p : db.productoDao().obtenerTodos()) {

                datos.append("ID: ")
                        .append(p.getId())
                        .append(" | ")
                        .append(p.getNombre())
                        .append(" | $")
                        .append(p.getPrecio())
                        .append("\n");
            }

            txtResultado.setText(datos.toString());

        });
    }
}
