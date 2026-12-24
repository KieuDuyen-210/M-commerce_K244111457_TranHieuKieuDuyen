package com.tranhieukieuduyen.talent_k24411t;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.DecelerateInterpolator;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_about);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialCardView cardProfile = findViewById(R.id.cardProfile);
        MaterialButton btnOpenLogin = findViewById(R.id.btnOpenLogin);
        MaterialButton btnOpenBmi = findViewById(R.id.btnOpenBmi);

        // Entrance animation
        cardProfile.setAlpha(0f);
        cardProfile.setTranslationY(60f);
        cardProfile.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(600)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        btnOpenLogin.setOnClickListener(v -> {
            Intent intent = new Intent(AboutActivity.this, LoginActivity.class);
            startActivity(intent);
        });

        btnOpenBmi.setOnClickListener(v -> {
            Intent intent = new Intent(AboutActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }
}
