package com.example.calculatorbytristanjaylobscs2;

import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.os.Bundle;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2; Button btnAdd, btnSubtract, btnMultiply, btnDivide; TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        result = findViewById(R.id.result);
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.os.Bundle;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

        public class MainActivity extends AppCompatActivity {
            EditText num1, num2; Button btnAdd, btnSubtract, btnMultiply, btnDivide; TextView result;

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                EdgeToEdge.enable(this);
                setContentView(R.layout.activity_main);


                num1 = findViewById(R.id.num1);
                num2 = findViewById(R.id.num2);
                btnAdd = findViewById(R.id.btnAdd);
                btnSubtract = findViewById(R.id.btnSubtract);
                btnMultiply = findViewById(R.id.btnMultiply);
                btnDivide = findViewById(R.id.btnDivide);
                result = findViewById(R.id.result);


                btnAdd.setOnClickListener(v -> calculate('+'));
                btnSubtract.setOnClickListener(v -> calculate('-'));
                btnMultiply.setOnClickListener(v -> calculate('*'));
                btnDivide.setOnClickListener(v -> calculate('/'));
            }
            private void calculate(char operator) {
                double n1 = Double.parseDouble(num1.getText().toString());
                double n2 = Double.parseDouble(num2.getText().toString());
                double res = 0;

                switch (operator) {
                    case '+':
                        res = n1 + n2;
                        break;
                    case '-':
                        res = n1 - n2;
                        break;
                    case '*':
                        res = n1 * n2;
                        break;
                    case '/':
                        if (n2 != 0) {
                            res = n1 / n2;
                        } else {
                            result.setText("Error: Division by zero");
                            return;
                        }
                        break;

                }
                result.setText("Result :"+res);
            }
        }

        btnAdd.setOnClickListener(v -> calculate('+'));
        btnSubtract.setOnClickListener(v -> calculate('-'));
        btnMultiply.setOnClickListener(v -> calculate('*'));
        btnDivide.setOnClickListener(v -> calculate('/'));
    }
    private void calculate(char operator) {
        double n1 = Double.parseDouble(num1.getText().toString());
        double n2 = Double.parseDouble(num2.getText().toString());
        double res = 0;

        switch (operator) {
            case '+':
                res = n1 + n2;
                break;
            case '-':
                res = n1 - n2;
                break;
            case '*':
                res = n1 * n2;
                break;
            case '/':
                if (n2 != 0) {
                    res = n1 / n2;
                } else {
                    result.setText("Error: Division by zero");
                    return;
                }
                break;

        }
        result.setText("Result :"+res);
    }
}