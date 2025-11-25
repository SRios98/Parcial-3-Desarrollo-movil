package com.example.parcial3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class VideoPromocionalActivity extends AppCompatActivity {

    private final String VIDEO_URL = "https://youtu.be/odT9n-pdEYU?si=Too4UAn0XjWX0Mga";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_promocional);

        ImageView imgVideo = findViewById(R.id.imgVideo);
        Button btnVolverMenu = findViewById(R.id.btnVolverMenu);

        // Abrir video al tocar imagen
        imgVideo.setOnClickListener(v -> abrirVideo());

        btnVolverMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(VideoPromocionalActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });

    }

    private void abrirVideo() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(VIDEO_URL));
        startActivity(intent);
    }
}
