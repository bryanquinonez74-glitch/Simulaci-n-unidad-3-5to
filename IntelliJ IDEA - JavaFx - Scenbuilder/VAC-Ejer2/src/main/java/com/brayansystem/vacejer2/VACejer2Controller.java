package com.brayansystem.vacejer2;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;

import javafx.scene.chart.XYChart;
import javafx.scene.control.TextField;

import java.util.Random;

public class VACejer2Controller {

    @FXML
    private TextField txtValor;


    @FXML
    private BarChart<String, Number> barChart;

    private Random random = new Random();
    private int[] frecuencias = new int[10];  // 10 intervalos de [0.0–1.0)
    private int totalGenerados = 0;

    @FXML
    public void initialize() {
        actualizarGrafica();
    }

    @FXML
    private void onGenerar() {
        // Genera un valor continuo entre 0 y 1
        double valor = random.nextDouble();
        txtValor.setText(String.format("Valor generado: %.4f", valor));

        // Incrementar el intervalo correspondiente
        int indice = (int) (valor * 10);
        if (indice == 10) indice = 9;
        frecuencias[indice]++;
        totalGenerados++;

        actualizarGrafica();
    }

    private void actualizarGrafica() {
        barChart.getData().clear();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Frecuencias");

        for (int i = 0; i < 10; i++) {
            double inicio = i * 0.1;
            double fin = (i + 1) * 0.1;
            String etiqueta = String.format("[%.1f - %.1f)", inicio, fin);
            serie.getData().add(new XYChart.Data<>(etiqueta, frecuencias[i]));
        }

        barChart.getData().add(serie);
    }
}
