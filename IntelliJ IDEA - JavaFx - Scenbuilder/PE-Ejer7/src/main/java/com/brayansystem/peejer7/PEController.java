package com.brayansystem.peejer7;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class PEController {

    @FXML
    private TextArea txtObservados;

    @FXML
    private TextArea txtEsperados;

    @FXML
    private TextField txtDecision;

    @FXML
    private TextField txtResultado;

    @FXML
    private void onCalcular() {
        try {
            // Leer los datos ingresados
            String[] obsStr = txtObservados.getText().split(",");
            String[] espStr = txtEsperados.getText().split(",");

            if (obsStr.length != espStr.length) {
                txtResultado.setText("Error: Las listas deben tener la misma cantidad de datos.");
                return;
            }

            double chiCuadrado = 0;
            int n = obsStr.length;

            for (int i = 0; i < n; i++) {
                double O = Double.parseDouble(obsStr[i].trim());
                double E = Double.parseDouble(espStr[i].trim());
                chiCuadrado += Math.pow(O - E, 2) / E;
            }

            // Grados de libertad = n - 1
            int gl = n - 1;

            // Valor crítico para α = 0.05 (aproximado)
            double valorCritico = obtenerValorCritico(gl);

            txtResultado.setText(String.format("χ² calculado = %.4f (gl = %d)", chiCuadrado, gl));

            if (chiCuadrado < valorCritico) {
                txtDecision.setText("✅ Se acepta H₀ (no hay diferencia significativa)");
            } else {
                txtDecision.setText("❌ Se rechaza H₀ (existe diferencia significativa)");
            }

        } catch (Exception e) {
            txtResultado.setText("Error: Verifica los datos ingresados.");
            txtDecision.setText("");
        }
    }

    // Valores críticos aproximados para α = 0.05
    private double obtenerValorCritico(int gl) {
        switch (gl) {
            case 1: return 3.84;
            case 2: return 5.99;
            case 3: return 7.81;
            case 4: return 9.49;
            case 5: return 11.07;
            default: return 11.07; // Por defecto
        }
    }
}
