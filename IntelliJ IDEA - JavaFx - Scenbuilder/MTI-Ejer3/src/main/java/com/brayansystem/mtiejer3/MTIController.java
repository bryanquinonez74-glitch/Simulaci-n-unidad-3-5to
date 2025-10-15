package com.brayansystem.mtiejer3;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MTIController {
    @FXML
    private TextField txtLambda;

    @FXML
    private TextField txtResultado;

    @FXML
    private BarChart<String, Number> barChart;

    private List<Double> numerosGenerados = new ArrayList<>();
    private Random random = new Random();

    @FXML
    private void onGenerar() {
        try {
            double lambda = Double.parseDouble(txtLambda.getText());
            if(lambda <= 0) {
                txtResultado.setText("λ debe ser mayor que 0");
                return;
            }

            // Método de la transformada inversa
            double u = random.nextDouble(); // uniforme [0,1)
            double x = -Math.log(1-u)/lambda;
            numerosGenerados.add(x);

            txtResultado.setText(String.format("Número generado: %.4f", x));

            actualizarGrafica();

        } catch (NumberFormatException e) {
            txtResultado.setText("Ingresa un valor numérico para λ");
        }
    }

    private void actualizarGrafica() {
        barChart.getData().clear();
        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Frecuencia");

        // Crear bins de 0.5 unidades
        int numBins = 10;
        double max = numerosGenerados.stream().mapToDouble(d -> d).max().orElse(1.0);
        double binSize = max/numBins;
        int[] frecuencias = new int[numBins];

        for(double num : numerosGenerados) {
            int bin = (int)Math.min(num / binSize, numBins-1);
            frecuencias[bin]++;
        }

        for(int i = 0; i < numBins; i++) {
            String label = String.format("%.2f", i*binSize);
            serie.getData().add(new XYChart.Data<>(label, frecuencias[i]));
        }

        barChart.getData().add(serie);
    }
}
