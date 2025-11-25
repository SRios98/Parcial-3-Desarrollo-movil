package com.example.parcial3;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SimulacionActivity extends AppCompatActivity {

    Spinner spinnerProductos;
    ImageView imgProducto;
    TextView txtPrecioProducto, txtResultado;
    EditText inputCantidad;
    Button btnCalcular, btnVolver;

    String[] productos = {
            "Boleta 2D",
            "Boleta 3D",
            "Combo Pro",
            "Combo Pro (2)",
            "Combo Fanático",
            "Cinecombito"
    };

    int[] precios = {13500, 19500, 35000, 55000, 25000, 19000};

    int[] imagenes = {
            R.drawable.boleta2d,
            R.drawable.boleta3d,
            R.drawable.combopro,
            R.drawable.combopro2,
            R.drawable.combofanatico,
            R.drawable.cinecombito
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulacion);

        spinnerProductos = findViewById(R.id.spinnerProductos);
        imgProducto = findViewById(R.id.imgProducto);
        txtPrecioProducto = findViewById(R.id.txtPrecioProducto);
        txtResultado = findViewById(R.id.txtResultado);
        inputCantidad = findViewById(R.id.inputCantidad);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnVolver = findViewById(R.id.btnVolverMenu);

        // Cargar productos en el spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                productos
        );
        spinnerProductos.setAdapter(adapter);

        // Cambiar precio e imagen al seleccionar producto
        spinnerProductos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                imgProducto.setImageResource(imagenes[position]);
                txtPrecioProducto.setText("Precio: $" + precios[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Calcular total
        btnCalcular.setOnClickListener(v -> {
            String cantidadStr = inputCantidad.getText().toString();

            if (cantidadStr.isEmpty()) {
                Toast.makeText(this, "Ingrese una cantidad válida", Toast.LENGTH_SHORT).show();
                return;
            }

            int cantidad = Integer.parseInt(cantidadStr);
            int precio = precios[spinnerProductos.getSelectedItemPosition()];
            int total = cantidad * precio;

            txtResultado.setText("Total: $" + total);
        });

        btnVolver.setOnClickListener(v -> finish());
    }
}