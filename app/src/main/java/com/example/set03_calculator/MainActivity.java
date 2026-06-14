package com.example.set03_calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private double previousResult = 0;
    private String currentOperator = "";
    private final StringBuilder currentInput = new StringBuilder();
    private boolean isNewCalculation = true;
    private boolean hasError = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        int[] digitButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : digitButtons) {
            findViewById(id).setOnClickListener(v -> {
                Button b = (Button) v;
                onDigitPressed(b.getText().toString());
            });
        }

        findViewById(R.id.btnAdd).setOnClickListener(v -> onOperatorPressed("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> onOperatorPressed("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> onOperatorPressed("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> onOperatorPressed("/"));
        findViewById(R.id.btnNum).setOnClickListener(v -> onOperatorPressed("^"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> onEqualPressed());
        findViewById(R.id.btnC).setOnClickListener(v -> resetCalculator());
    }

    private void onDigitPressed(String digit) {
        if (hasError) return;

        if (isNewCalculation) {
            currentInput.setLength(0);
            isNewCalculation = false;
        }

        currentInput.append(digit);
        updateDisplay(currentInput.toString());
    }

    private void onOperatorPressed(String operator) {
        if (hasError) return;

        if (currentInput.length() > 0) {
            if (currentOperator.isEmpty()) {
                previousResult = Double.parseDouble(currentInput.toString());
            } else {
                calculatePending();
            }
            if (hasError) return;
            currentInput.setLength(0);
        }

        currentOperator = operator;
        isNewCalculation = false;
    }

    private void onEqualPressed() {
        if (hasError || currentOperator.isEmpty()) return;

        if (currentInput.length() > 0) {
            calculatePending();
            if (hasError) return;
            currentInput.setLength(0);
        }

        currentOperator = "";
        isNewCalculation = true;
    }

    private void calculatePending() {
        if (currentInput.length() == 0) return;
        double currentVal = Double.parseDouble(currentInput.toString());

        switch (currentOperator) {
            case "+":
                previousResult += currentVal;
                break;
            case "-":
                previousResult -= currentVal;
                break;
            case "*":
                previousResult *= currentVal;
                break;
            case "/":
                if (currentVal == 0) {
                    hasError = true;
                    updateDisplay("Error");
                    return;
                }
                previousResult /= currentVal;
                break;
            case "^":
                previousResult = Math.pow(previousResult, currentVal);
                break;
        }

        if (previousResult == (long) previousResult) {
            updateDisplay(String.valueOf((long) previousResult));
        } else {
            updateDisplay(String.valueOf(previousResult));
        }
    }

    private void resetCalculator() {
        previousResult = 0;
        currentOperator = "";
        currentInput.setLength(0);
        isNewCalculation = true;
        hasError = false;
        updateDisplay("0");
    }

    private void updateDisplay(String text) {
        tvDisplay.setText(text);
    }
}