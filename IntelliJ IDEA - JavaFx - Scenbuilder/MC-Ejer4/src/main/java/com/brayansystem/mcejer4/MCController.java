package com.brayansystem.mcejer4;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class MCController {
    @FXML
    private TextField txtN;
    @FXML
    private Button btnSimular;
    @FXML
    private TextArea txtResultado;
    @FXML
    private BarChart<String, Number> chartResultados;

    @FXML
    private void onSimular() {
        txtResultado.clear();
        chartResultados.getData().clear();

        try {
            int n = Integer.parseInt(txtN.getText());
            Random random = new Random();

            // Contador de frecuencias de la suma de dos dados
            Map<Integer, Integer> frecuencias = new HashMap<>();

            for (int i = 0; i < n; i++) {
                int dado1 = random.nextInt(6) + 1; // 1 a 6
                int dado2 = random.nextInt(6) + 1;
                int suma = dado1 + dado2; // Convolución = suma de dos variables
                frecuencias.put(suma, frecuencias.getOrDefault(suma, 0) + 1);
            }

            // Mostrar resultados en el TextArea
            StringBuilder sb = new StringBuilder("Suma\tFrecuencia\n");
            for (int i = 2; i <= 12; i++) {
                int freq = frecuencias.getOrDefault(i, 0);
                sb.append(i).append("\t").append(freq).append("\n");
            }
            txtResultado.setText(sb.toString());

            // Mostrar resultados en el gráfico
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName("Frecuencia de sumas");
            for (int i = 2; i <= 12; i++) {
                series.getData().add(new XYChart.Data<>(String.valueOf(i), frecuencias.getOrDefault(i, 0)));
            }
            chartResultados.getData().add(series);

        } catch (NumberFormatException e) {
            txtResultado.setText("Por favor ingresa un número válido de simulaciones.");
        }
    }
}
