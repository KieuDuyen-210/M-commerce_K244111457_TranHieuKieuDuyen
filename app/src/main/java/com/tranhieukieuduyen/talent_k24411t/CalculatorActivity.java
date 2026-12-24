package com.tranhieukieuduyen.talent_k24411t;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorActivity extends AppCompatActivity {

    TextView txtFormula;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_calculator);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addViews();
    }

    private void addViews() {
        //assign cell memory on RAM for txtFormula
        txtFormula=findViewById(R.id.txtFormula);
    }

    public void inputData(View view) {
        Button btnClicked=(Button) view;
        StringBuilder builder=new StringBuilder();
        //get existing data form formula
        builder.append(txtFormula.getText());
        builder.append(btnClicked.getText());
        //re-assign formula:
        txtFormula.setText(builder.toString());
    }

    public void clearData(View view) {
        txtFormula.setText("");
    }

    public void clearData_onebyone(View view) {
        StringBuilder builder=new StringBuilder();
        builder.append(txtFormula.getText());
        builder.deleteCharAt(builder.length()-1);
        txtFormula.setText(builder.toString());
    }

    public void solve(View view) {
        String exp = txtFormula.getText().toString().trim();
        if (exp.isEmpty()) return;

        // Chuẩn hóa ký hiệu nhân chia nếu dùng nút × hoặc ÷
        exp = exp.replace("×", "*").replace("÷", "/");

        try {
            double result = 0;

            if (exp.contains("+")) {
                String[] parts = exp.split("\\+");
                result = Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]);
            } else if (exp.contains("*")) {
                String[] parts = exp.split("\\*");
                result = Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]);
            } else if (exp.contains("/")) {
                String[] parts = exp.split("/");
                double b = Double.parseDouble(parts[1]);
                if (b == 0) {
                    txtFormula.setText("Error");
                    return;
                }
                result = Double.parseDouble(parts[0]) / b;
            } else if (exp.contains("-")) {
                String[] parts = exp.split("-");
                // Xử lý trường hợp số đầu là số âm (vd: -5-3)
                if (parts.length == 2) {
                    result = Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]);
                } else if (parts.length == 3 && parts[0].isEmpty()) {
                    result = -Double.parseDouble(parts[1]) - Double.parseDouble(parts[2]);
                }
            } else {
                return;
            }

            // Nếu kết quả là số nguyên (vd: 8.0) thì bỏ .0 đi thành 8
            if (result == (long) result) {
                txtFormula.setText(String.valueOf((long) result));
            } else {
                txtFormula.setText(String.valueOf(result));
            }
        } catch (Exception e) {
            txtFormula.setText("Error");
        }
    }
}