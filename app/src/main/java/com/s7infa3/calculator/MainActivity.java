
package com.s7infa3.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;

public class MainActivity extends AppCompatActivity {

    private TextView resultDisplay;
    private CalculatorModel model;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);
        resultDisplay = findViewById(R.id.resultDisplay);

        // Restaurer le dernier résultat sauvegardé
        SharedPreferences savedPreferences =
                getSharedPreferences("CalculatorPrefs", MODE_PRIVATE);

        String lastResult = savedPreferences.getString("lastResult", "0");

        resultDisplay.setText(lastResult);

        model = new CalculatorModel();

        // Connecter les boutons chiffres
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


        // Connecter le bouton point pour les nombres à virgule
        Button buttonDot = findViewById(R.id.buttonDot);

        buttonDot.setOnClickListener(v -> {

            String current = resultDisplay.getText().toString();
            String result = model.addDot(current);
            resultDisplay.setText(result);
        });

        // Connecter les boutons operation
        setOperatorListener(R.id.buttonAdd, "+");
        setOperatorListener(R.id.buttonSub, "−");
        setOperatorListener(R.id.buttonMul, "×");
        setOperatorListener(R.id.buttonDiv, "÷");

        // Connecter le bouton égal
        Button buttonEqual = findViewById(R.id.buttonEqual);

        buttonEqual.setOnClickListener(v -> {

            String current = resultDisplay.getText().toString();
            String result = model.calculate(current);
            resultDisplay.setText(result);

            SharedPreferences preferences =
                    getSharedPreferences("CalculatorPrefs", MODE_PRIVATE);

            preferences.edit()
                    .putString("lastResult", result)
                    .apply();
        });

        // Connecter le bouton clear
        Button buttonClear = findViewById(R.id.buttonClear);

        buttonClear.setOnClickListener(v -> {
            model.clear();
            resultDisplay.setText("0");
        });
    }



    // Connecter un bouton chiffre
    private void setDigitListener(int buttonId) {

        Button button = findViewById(buttonId);

        button.setOnClickListener(v -> {

            String digit = button.getText().toString();
            String current = resultDisplay.getText().toString();
            String result = model.addDigit(current, digit);
            resultDisplay.setText(result);
        });
    }

    // Connecter un bouton operation
    private void setOperatorListener(int buttonId, String operator) {

        Button button = findViewById(buttonId);

        button.setOnClickListener(v -> {

            String current = resultDisplay.getText().toString();
            String result = model.setOp(current, operator);
            resultDisplay.setText(result);
        });
    }
}
