package com.example.parcial3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class RedesSocialesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_redes_sociales);

        LinearLayout facebook = findViewById(R.id.imgFacebook).getParent() instanceof LinearLayout
                ? (LinearLayout) findViewById(R.id.imgFacebook).getParent()
                : null;

        LinearLayout twitter = findViewById(R.id.imgX).getParent() instanceof LinearLayout
                ? (LinearLayout) findViewById(R.id.imgX).getParent()
                : null;

        LinearLayout instagram = findViewById(R.id.imgInstagram).getParent() instanceof LinearLayout
                ? (LinearLayout) findViewById(R.id.imgInstagram).getParent()
                : null;

        Button btnVolverMenu = findViewById(R.id.btnVolverMenu);

        if (facebook != null) {
            facebook.setOnClickListener(v -> {
                abrirEnlace("https://www.facebook.com/cinecolombiaoficial");
            });
        }

        if (twitter != null) {
            twitter.setOnClickListener(v -> {
                abrirEnlace("https://x.com/Cine_Colombia");
            });
        }


        if (instagram != null) {
            instagram.setOnClickListener(v -> {
                abrirEnlace("https://www.instagram.com/cinecolombia/#");
            });
        }

        btnVolverMenu.setOnClickListener(v -> finish());
    }

    private void abrirEnlace(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}
