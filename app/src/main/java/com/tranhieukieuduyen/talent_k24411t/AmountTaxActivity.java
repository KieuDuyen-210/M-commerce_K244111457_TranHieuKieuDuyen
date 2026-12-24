package com.tranhieukieuduyen.talent_k24411t;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class AmountTaxActivity extends AppCompatActivity {

    EditText edtSalary;
    EditText edtDependents;
    TextView txtNetSalary;
    TextView txtTaxAmount;
    Button btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_amount_tax);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                processCloseActivity();
            }
        });
    }

    private void processCloseActivity() {
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setMessage(getResources().getText(R.string.str_ask_for_close));
        builder.setPositiveButton(R.string.str_say_yes, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                finish();
            }
        });
        builder.setNegativeButton(R.string.str_say_no, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        builder.setIcon(android.R.drawable.ic_dialog_alert);
        AlertDialog dialog=builder.create();
        dialog.show();
    }

    private void addViews() {
        edtSalary = findViewById(R.id.edtSalary);
        edtDependents = findViewById(R.id.edtDependents);
        txtNetSalary = findViewById(R.id.txtNetSalary);
        txtTaxAmount = findViewById(R.id.txtTaxAmount);
        btnClose = findViewById(R.id.btnClose);
    }

    public void doTaxSimple(View view) {
        try {
            String salaryStr = edtSalary.getText().toString().trim();
            if (salaryStr.isEmpty()) return;
            int salary = Integer.parseInt(salaryStr);
            int tax = getAmountTaxSimple(salary);
            int netSalary = salary - tax;
            txtTaxAmount.setText(String.valueOf(tax));
            txtNetSalary.setText(String.valueOf(netSalary));
        } catch (NumberFormatException e) {
            txtTaxAmount.setText("0");
            txtNetSalary.setText("0");
        }
    }

    int getAmountTaxSimple(int salary) {
        boolean isMillions = (salary > 0 && salary < 1000);
        long s = isMillions ? (long) salary * 1000000L : salary;

        double tax;
        if (s <= 5000000) {
            tax = s * 0.05;
        } else if (s <= 10000000) {
            tax = 5000000 * 0.05 + (s - 5000000) * 0.10;
        } else if (s <= 18000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + (s - 10000000) * 0.15;
        } else if (s <= 32000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + (s - 18000000) * 0.20;
        } else if (s <= 52000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + 14000000 * 0.20 + (s - 32000000) * 0.25;
        } else if (s <= 80000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + 14000000 * 0.20 + 20000000 * 0.25 + (s - 52000000) * 0.30;
        } else {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + 14000000 * 0.20 + 20000000 * 0.25 + 28000000 * 0.30 + (s - 80000000) * 0.35;
        }

        if (isMillions) {
            return (int) Math.round(tax / 1000000.0);
        }
        return (int) Math.round(tax);
    }

    public void doTaxFull(View view) {
        try {
            String salaryStr = edtSalary.getText().toString().trim();
            String depStr = edtDependents.getText().toString().trim();
            if (salaryStr.isEmpty()) return;
            int salary = Integer.parseInt(salaryStr);
            int dependents = depStr.isEmpty() ? 0 : Integer.parseInt(depStr);

            int tax = getAmountTaxFull(salary, dependents);

            boolean isMillions = (salary > 0 && salary < 1000);
            double s = isMillions ? salary * 1000000.0 : salary;
            double insurance = s * 0.105;
            double net = s - insurance - (isMillions ? tax * 1000000.0 : tax);

            int netSalary = isMillions ? (int) Math.round(net / 1000000.0) : (int) Math.round(net);

            txtTaxAmount.setText(String.valueOf(tax));
            txtNetSalary.setText(String.valueOf(netSalary));
        } catch (NumberFormatException e) {
            txtTaxAmount.setText("0");
            txtNetSalary.setText("0");
        }
    }

    int getAmountTaxFull(int salary, int dependents) {
        boolean isMillions = (salary > 0 && salary < 1000);
        double s = isMillions ? salary * 1000000.0 : salary;

        double selfDeduction = 11000000.0; // 11 triệu giảm trừ bản thân
        double dependentDeduction = dependents * 4400000.0; // 4.4 triệu/người phụ thuộc
        double insurance = s * 0.105; // 10.5% bảo hiểm bắt buộc

        double taxableIncome = s - insurance - selfDeduction - dependentDeduction;
        if (taxableIncome <= 0) {
            return 0;
        }

        double tax;
        if (taxableIncome <= 5000000) {
            tax = taxableIncome * 0.05;
        } else if (taxableIncome <= 10000000) {
            tax = 5000000 * 0.05 + (taxableIncome - 5000000) * 0.10;
        } else if (taxableIncome <= 18000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + (taxableIncome - 10000000) * 0.15;
        } else if (taxableIncome <= 32000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + (taxableIncome - 18000000) * 0.20;
        } else if (taxableIncome <= 52000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + 14000000 * 0.20 + (taxableIncome - 32000000) * 0.25;
        } else if (taxableIncome <= 80000000) {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + 14000000 * 0.20 + 20000000 * 0.25 + (taxableIncome - 52000000) * 0.30;
        } else {
            tax = 5000000 * 0.05 + 5000000 * 0.10 + 8000000 * 0.15 + 14000000 * 0.20 + 20000000 * 0.25 + 28000000 * 0.30 + (taxableIncome - 80000000) * 0.35;
        }

        if (isMillions) {
            return (int) Math.round(tax / 1000000.0);
        }
        return (int) Math.round(tax);
    }
}