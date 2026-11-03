package com.s7infa3.calculator;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView resultDisplay;
    private CalculatorModel model;

    private final ArrayList<String> historyList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultDisplay = findViewById(R.id.resultDisplay);
        model = new CalculatorModel();

        // Si rotation on garde la dernière valeur
        if (savedInstanceState != null) {
            String savedText = savedInstanceState.getString("display_text", "0");
            resultDisplay.setText(savedText);

            CalculatorModel savedModel = (CalculatorModel) savedInstanceState.getSerializable("calculator_model");
            if (savedModel != null) {
                model = savedModel;
            }

            ArrayList<String> savedHistory = savedInstanceState.getStringArrayList("history_list");
            if (savedHistory != null) {
                historyList.clear();
                historyList.addAll(savedHistory);
            }
        } else {
            // Premier lancement on restaure la dernière valeur enregistrée
            SharedPreferences savedPreferences = getSharedPreferences("CalculatorPrefs", MODE_PRIVATE);
            String lastResult = savedPreferences.getString("lastResult", "0");
            resultDisplay.setText(lastResult);
        }

        // Boutons chiffres
        setDigitListener(R.id.button0);
        setDigitListener(R.id.button1);
        setDigitListener(R.id.button2);
        setDigitListener(R.id.button3);
        setDigitListener(R.id.button4);
        setDigitListener(R.id.button5);
        setDigitListener(R.id.button6);
        setDigitListener(R.id.button7);
        setDigitListener(R.id.button8);
        setDigitListener(R.id.button9);

        // Virgule
        Button buttonDot = findViewById(R.id.buttonDot);
        buttonDot.setOnClickListener(v -> {
            String current = resultDisplay.getText().toString();
            String result = model.addDot(current);
            resultDisplay.setText(result);
        });

        // Opérations
        setOperatorListener(R.id.buttonAdd, "+");
        setOperatorListener(R.id.buttonSub, "−");
        setOperatorListener(R.id.buttonMul, "×");
        setOperatorListener(R.id.buttonDiv, "÷");

        // Bouton = avec enregistrement dans l'historique
        Button buttonEqual = findViewById(R.id.buttonEqual);
        buttonEqual.setOnClickListener(v -> {
            String current = resultDisplay.getText().toString();
            String result = model.calculate(current);
            resultDisplay.setText(result);

            if (!"Error".equals(result)) {
                String operation = model.getLastOperation();
                if (!operation.isEmpty()) {
                    historyList.add(operation + " = " + result);
                } else {
                    historyList.add(result);
                }

                SharedPreferences preferences = getSharedPreferences("CalculatorPrefs", MODE_PRIVATE);
                preferences.edit().putString("lastResult", result).apply();
            }
        });

        // Bouton Clear (C)
        Button buttonClear = findViewById(R.id.buttonClear);
        buttonClear.setOnClickListener(v -> {
            model.clear();
            resultDisplay.setText(getString(R.string.initial_display));
        });

        // Boutons +/- et retour arrière
        Button buttonSign = findViewById(R.id.buttonSign);
        buttonSign.setOnClickListener(v -> {
            String current = resultDisplay.getText().toString();
            String result = model.ChangementSign(current);
            resultDisplay.setText(result);
        });

        Button buttonBack = findViewById(R.id.buttonBack);
        buttonBack.setOnClickListener(v -> {
            String current = resultDisplay.getText().toString();
            String result = model.backspace(current);
            resultDisplay.setText(result);
        });

        // Bouton historique
        Button buttonHistory = findViewById(R.id.buttonHistory);
        if (buttonHistory != null) {
            buttonHistory.setOnClickListener(v -> {
                Intent intent = new Intent(this, HistoryActivity.class);
                intent.putStringArrayListExtra(HistoryActivity.EXTRA_HISTORY, historyList);
                startActivity(intent);
            });
        }
    }

    private void setDigitListener(int buttonId) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            String digit = button.getText().toString();
            String current = resultDisplay.getText().toString();
            String result = model.addDigit(current, digit);
            resultDisplay.setText(result);
        });
    }

    private void setOperatorListener(int buttonId, String operator) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            String current = resultDisplay.getText().toString();
            String result = model.setOp(current, operator);
            resultDisplay.setText(result);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("display_text", resultDisplay.getText().toString());
        outState.putSerializable("calculator_model", model);
        outState.putStringArrayList("history_list", historyList);
    }
}