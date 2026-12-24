package com.tranhieukieuduyen.talent_k24411t;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etHeight, etWeight;
    private MaterialCardView cardResult;
    private TextView tvBmiValue, tvBmiCategory, tvBmiAdvice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Edge to edge support
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            var systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        MaterialButton btnCalculate = findViewById(R.id.btnCalculate);
        cardResult = findViewById(R.id.cardResult);
        tvBmiValue = findViewById(R.id.tvBmiValue);
        tvBmiCategory = findViewById(R.id.tvBmiCategory);
        tvBmiAdvice = findViewById(R.id.tvBmiAdvice);

        btnCalculate.setOnClickListener(v -> calculateBmi());
    }

    private void calculateBmi() {
        String heightStr = etHeight.getText() != null ? etHeight.getText().toString().trim() : "";
        String weightStr = etWeight.getText() != null ? etWeight.getText().toString().trim() : "";

        if (TextUtils.isEmpty(heightStr)) {
            etHeight.setError("Please enter your height");
            etHeight.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(weightStr)) {
            etWeight.setError("Please enter your weight");
            etWeight.requestFocus();
            return;
        }

        try {
            double heightCm = Double.parseDouble(heightStr);
            double weightKg = Double.parseDouble(weightStr);

            if (heightCm <= 0 || weightKg <= 0) {
                Toast.makeText(this, "Height and weight must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }

            // Convert height from cm to meters
            double heightM = heightCm / 100.0;
            double bmi = weightKg / (heightM * heightM);

            displayBmiResult(bmi);
            hideKeyboard();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numeric values", Toast.LENGTH_SHORT).show();
        }
    }

    private void displayBmiResult(double bmi) {
        cardResult.setVisibility(View.VISIBLE);
        tvBmiValue.setText(String.format(java.util.Locale.getDefault(), "%.1f", bmi));

        String category;
        String advice;
        int color;

        if (bmi < 18.5) {
            category = "Underweight";
            advice = "You have a lower body weight than normal. Consider eating more nutrient-dense meals and consult a nutritionist if needed.";
            color = Color.parseColor("#2196F3"); // Blue
        } else if (bmi >= 18.5 && bmi < 25.0) {
            category = "Normal Weight";
            advice = "Congratulations! You have a healthy body weight. Keep maintaining your balanced diet and regular physical activity.";
            color = Color.parseColor("#4CAF50"); // Green
        } else if (bmi >= 25.0 && bmi < 30.0) {
            category = "Overweight";
            advice = "You are slightly overweight. Incorporating more aerobic exercise and watching your calorie intake can help reach your ideal weight.";
            color = Color.parseColor("#FF9800"); // Orange
        } else {
            category = "Obesity";
            advice = "Your BMI indicates obesity. It is recommended to consult a healthcare professional or doctor for personalized guidance and health checkups.";
            color = Color.parseColor("#F44336"); // Red
        }

        tvBmiCategory.setText(category);
        tvBmiCategory.setTextColor(color);
        tvBmiAdvice.setText(advice);

        // Smooth scroll to result
        cardResult.getParent().requestChildFocus(cardResult, cardResult);
    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }
}
