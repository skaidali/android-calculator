package com.s7infa3.calculator;

public class CalculatorModel {

    private Double val1 = null;
    private String op = null;
    private boolean isNew = true;

    // Ajoute un chiffre à l'écran
    public String addDigit(String ecran, String chiffre) {
        if (isNew || ecran.equals("0") || ecran.equals("Error")) {
            isNew = false;
            return chiffre;
        }
        return ecran + chiffre;
    }

    // Ajoute une virgule
    public String addDot(String ecran) {
        if (isNew || ecran.equals("Error")) {
            isNew = false;
            return "0.";
        }
        if (!ecran.contains(".")) {
            return ecran + ".";
        }
        return ecran;
    }

    // Bouton C : tout effacer
    public void clear() {
        val1 = null;
        op = null;
        isNew = true;
    }

    // Clic sur +, -, *, /
    public String setOp(String ecran, String newOp) {
        if (ecran.equals("Error")) return ecran;

        try {
            double current = Double.parseDouble(ecran);
            // Si on avait déjà un calcul en attente (ex: 2 + 3 +)
            if (val1 != null && op != null && !isNew) {
                current = doMath(val1, current, op);
            }
            val1 = current;
            op = newOp;
            isNew = true;
            return format(current);
        } catch (ArithmeticException e) {
            clear();
            return "Error";
        } catch (Exception e) {
            clear();
            return "0";
        }
    }

    // Quand on clique sur =
    public String calculate(String ecran) {
        if (val1 == null || op == null || ecran.equals("Error")) {
            return ecran;
        }

        try {
            double val2 = Double.parseDouble(ecran);
            double res = doMath(val1, val2, op);
            clear();
            return format(res);
        } catch (ArithmeticException e) {
            clear();
            return "Error";
        } catch (Exception e) {
            clear();
            return "0";
        }
    }

    // on fait le vrai calcul mathématique
    private double doMath(double a, double b, String operator) {
        switch (operator) {
            // On prend en compte le fait qu'il peut y avoir plusieurs symboles
            case "+": return a + b;
            case "-": // Symbole - parfois différent selon l'OS
            case "−": return a - b;
            case "*":
            case "×": return a * b;
            case "/":
            case "÷":
                if (b == 0.0) throw new ArithmeticException("Zero");
                return a / b;
            default: return b;
        }
    }

    // Enlève le ".0" si c'est un nombre entier
    private String format(double val) {
        if (val == (long) val) {
            return String.valueOf((long) val);
        }
        return String.valueOf(val);
    }
}