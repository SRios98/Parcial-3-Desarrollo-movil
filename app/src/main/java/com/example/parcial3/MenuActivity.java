package com.example.parcial3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    Button btnMisionVision, btnQuienesSomos, btnGaleria, btnVideoPromo, btnContactanos;
    Button btnRedesSociales, btnSimulacion, btnCerrarSesion, btnTemaPrincipal;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnTemaPrincipal = findViewById(R.id.btnTemaPrincipal);
        btnMisionVision = findViewById(R.id.btnMisionVision);
        btnQuienesSomos = findViewById(R.id.btnQuienesSomos);
        btnGaleria = findViewById(R.id.btnGaleria);
        btnVideoPromo = findViewById(R.id.btnVideoPromo);
        btnContactanos = findViewById(R.id.btnContactanos);
        btnRedesSociales = findViewById(R.id.btnRedesSociales);
        btnSimulacion = findViewById(R.id.btnSimulacion);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);


        btnMisionVision.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MisionVisionActivity.class);
            startActivity(intent);
        });

        btnQuienesSomos.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, QuienesSomosActivity.class);
            startActivity(intent);
        });

        btnGaleria.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, GaleriaActivity.class);
            startActivity(intent);
        });

        btnVideoPromo.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, VideoPromocionalActivity.class);
            startActivity(intent);
        });

        btnContactanos.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, ContactoActivity.class);
            startActivity(intent);
        });

        btnRedesSociales.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, RedesSocialesActivity.class);
            startActivity(intent);
        });

        btnSimulacion.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, SimulacionActivity.class);
            startActivity(intent);
        });

        btnTemaPrincipal.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, TemaPrincipalActivity.class);
            startActivity(intent);
        });

        btnCerrarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}

