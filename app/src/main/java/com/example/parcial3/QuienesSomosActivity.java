package com.example.parcial3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class QuienesSomosActivity extends AppCompatActivity  {

    ImageView imgEquipo;
    TextView tvTituloQuienes;

    Button btnVolverMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quienes_somos);

        imgEquipo = findViewById(R.id.imgEquipo);
        tvTituloQuienes = findViewById(R.id.tvTituloQuienes);
        btnVolverMenu = findViewById(R.id.btnVolverMenu);


        // Efecto pequeño de entrada
        tvTituloQuienes.setAlpha(0f);
        tvTituloQuienes.animate().alpha(1f).setDuration(900).start();

        imgEquipo.setScaleX(0.7f);
        imgEquipo.setScaleY(0.7f);
        imgEquipo.animate().scaleX(1f).scaleY(1f).setDuration(900).start();

        btnVolverMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(QuienesSomosActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

}
