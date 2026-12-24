package com.tranhieukieuduyen.talent_k24411t;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etUsername, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        MaterialButton btnClose = findViewById(R.id.btnClose);

        // Run enter animations
        runEntryAnimations();

        btnLogin.setOnClickListener(v -> handleLogin());
        btnClose.setOnClickListener(v -> finish());
    }

    private void runEntryAnimations() {
        ImageView ivLogo = findViewById(R.id.ivLogo);
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        TextView tvSubtitle = findViewById(R.id.tvSubtitle);
        MaterialCardView cardLogin = findViewById(R.id.cardLogin);

        // Initial setup for animation
        float translationY = 60f;
        ivLogo.setAlpha(0f);
        ivLogo.setTranslationY(translationY);
        tvWelcome.setAlpha(0f);
        tvWelcome.setTranslationY(translationY);
        tvSubtitle.setAlpha(0f);
        tvSubtitle.setTranslationY(translationY);
        cardLogin.setAlpha(0f);
        cardLogin.setTranslationY(translationY);

        long duration = 600;
        DecelerateInterpolator interpolator = new DecelerateInterpolator();

        ivLogo.animate().alpha(1f).translationY(0f).setDuration(duration).setInterpolator(interpolator).start();
        tvWelcome.animate().alpha(1f).translationY(0f).setDuration(duration).setStartDelay(100).setInterpolator(interpolator).start();
        tvSubtitle.animate().alpha(1f).translationY(0f).setDuration(duration).setStartDelay(200).setInterpolator(interpolator).start();
        cardLogin.animate().alpha(1f).translationY(0f).setDuration(duration).setStartDelay(300).setInterpolator(interpolator).start();
    }

    private void handleLogin() {
        String username = etUsername.getText() != null ? etUsername.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

        if (TextUtils.isEmpty(username)) {
            etUsername.setError("Please enter username");
            etUsername.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Please enter password");
            etPassword.requestFocus();
            return;
        }

        // Simple demo authentication check (e.g., username: duyenthk)
        if ("duyenthk".equals(username)) {
            Toast.makeText(this, "Login Successful! Welcome " + username, Toast.LENGTH_SHORT).show();

            // Navigate to MainActivity (BMI app)
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
        }
    }
}
