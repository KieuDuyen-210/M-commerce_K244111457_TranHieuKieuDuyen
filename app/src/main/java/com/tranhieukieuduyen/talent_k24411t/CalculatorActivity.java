package com.tranhieukieuduyen.talent_k24411t;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorActivity extends AppCompatActivity {

    TextView txtFormula, txtHistory;
    double memory = 0.0;
    boolean isNewCalculation = false;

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
        txtFormula = findViewById(R.id.txtFormula);
        txtHistory = findViewById(R.id.txtHistory);
    }

    public void inputData(View view) {
        Button btnClicked = (Button) view;
        String btnText = btnClicked.getText().toString();
        String currentText = txtFormula.getText().toString();

        if (isNewCalculation) {
            if (isOperator(btnText)) {
                isNewCalculation = false;
            } else {
                currentText = "0";
                isNewCalculation = false;
            }
        }

        if (currentText.equals("0") && !isOperator(btnText) && !btnText.equals(".")) {
            if (btnText.equals("%")) {
                txtFormula.setText("0%");
            } else {
                txtFormula.setText(btnText);
            }
            return;
        }

        // Prevent multiple consecutive operators or invalid decimals
        if (isOperator(btnText) && isOperator(String.valueOf(currentText.charAt(currentText.length() - 1)))) {
            currentText = currentText.substring(0, currentText.length() - 1);
        }

        txtFormula.setText(currentText + btnText);
    }

    private boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("×") || s.equals("÷") || s.equals("%");
    }

    public void clearData(View view) {
        txtFormula.setText("0");
        txtHistory.setText("");
        isNewCalculation = false;
    }

    public void clearEntry(View view) {
        txtFormula.setText("0");
    }

    public void clearData_onebyone(View view) {
        String currentText = txtFormula.getText().toString();
        if (currentText.length() > 1) {
            txtFormula.setText(currentText.substring(0, currentText.length() - 1));
        } else {
            txtFormula.setText("0");
        }
    }

    public void toggleSign(View view) {
        String currentText = txtFormula.getText().toString();
        if (currentText.equals("0") || currentText.isEmpty()) return;

        if (currentText.startsWith("-")) {
            txtFormula.setText(currentText.substring(1));
        } else {
            txtFormula.setText("-" + currentText);
        }
    }

    public void scientificAction(View view) {
        Button btn = (Button) view;
        String action = btn.getText().toString();
        String currentText = txtFormula.getText().toString();

        try {
            double val = Double.parseDouble(currentText);
            double result = 0;

            switch (action) {
                case "1/x":
                    if (val == 0) {
                        txtFormula.setText("Error");
                        isNewCalculation = true;
                        return;
                    }
                    result = 1 / val;
                    txtHistory.setText("1/" + formatNum(val));
                    break;
                case "x²":
                    result = val * val;
                    txtHistory.setText("sqr(" + formatNum(val) + ")");
                    break;
                case "√":
                    if (val < 0) {
                        txtFormula.setText("Error");
                        isNewCalculation = true;
                        return;
                    }
                    result = Math.sqrt(val);
                    txtHistory.setText("√(" + formatNum(val) + ")");
                    break;
            }

            txtFormula.setText(formatNum(result));
            isNewCalculation = true;
        } catch (NumberFormatException e) {
            txtFormula.setText("Error");
            isNewCalculation = true;
        }
    }

    public void memoryAction(View view) {
        Button btn = (Button) view;
        String action = btn.getText().toString();
        String currentText = txtFormula.getText().toString();

        double val = 0;
        try {
            val = Double.parseDouble(currentText);
        } catch (NumberFormatException ignored) {}

        switch (action) {
            case "MC":
                memory = 0.0;
                Toast.makeText(this, "Memory Cleared", Toast.LENGTH_SHORT).show();
                break;
            case "MR":
                txtFormula.setText(formatNum(memory));
                isNewCalculation = true;
                break;
            case "M+":
                memory += val;
                Toast.makeText(this, "Memory Added: " + formatNum(memory), Toast.LENGTH_SHORT).show();
                isNewCalculation = true;
                break;
            case "M-":
                memory -= val;
                Toast.makeText(this, "Memory Subtracted: " + formatNum(memory), Toast.LENGTH_SHORT).show();
                isNewCalculation = true;
                break;
            case "MS":
                memory = val;
                Toast.makeText(this, "Memory Stored: " + formatNum(memory), Toast.LENGTH_SHORT).show();
                isNewCalculation = true;
                break;
        }
    }

    public void solve(View view) {
        String exp = txtFormula.getText().toString().trim();
        if (exp.isEmpty()) return;

        txtHistory.setText(exp + " =");

        // Handle percentage if present at the end
        if (exp.endsWith("%")) {
            try {
                double val = Double.parseDouble(exp.substring(0, exp.length() - 1));
                double res = val / 100.0;
                txtFormula.setText(formatNum(res));
                isNewCalculation = true;
                return;
            } catch (Exception e) {
                txtFormula.setText("Error");
                isNewCalculation = true;
                return;
            }
        }

        // Normalize operators
        exp = exp.replace("×", "*").replace("÷", "/");

        try {
            double result = eval(exp);
            txtFormula.setText(formatNum(result));
            isNewCalculation = true;
        } catch (Exception e) {
            txtFormula.setText("Error");
            isNewCalculation = true;
        }
    }

    private String formatNum(double result) {
        if (Double.isNaN(result) || Double.isInfinite(result)) {
            return "Error";
        }
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }

    // Robust arithmetic expression evaluator supporting operator precedence
    private double eval(final String str) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < str.length()) ? str.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char) ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                while (true) {
                    if (eat('+')) x += parseTerm(); // addition
                    else if (eat('-')) x -= parseTerm(); // subtraction
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                while (true) {
                    if (eat('*')) x *= parseFactor(); // multiplication
                    else if (eat('/')) {
                        double divisor = parseFactor();
                        if (divisor == 0) throw new ArithmeticException("Division by zero");
                        x /= divisor; // division
                    } else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor(); // unary plus
                if (eat('-')) return -parseFactor(); // unary minus

                double x;
                int startPos = pos;
                if (eat('(')) {
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9' || ch == '.')) nextChar();
                    x = Double.parseDouble(str.substring(startPos, pos));
                } else {
                    throw new RuntimeException("Unexpected: " + (char) ch);
                }
                return x;
            }
        }.parse();
    }
}