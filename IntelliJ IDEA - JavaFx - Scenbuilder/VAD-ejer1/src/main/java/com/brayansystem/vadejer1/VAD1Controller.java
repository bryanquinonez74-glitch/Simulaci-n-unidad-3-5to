package com.brayansystem.vadejer1;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.TextField;

import java.util.Random;

public class VAD1Controller {
    @FXML
    private TextField txtResultado;

    @FXML
    private BarChart<String, Number> barChart;

    private int[] frecuencias = new int[6];
    private Random random = new Random();

    @FXML
    public void initialize() {
        actualizarGrafica();
    }

    @FXML
    private void onLanzar() {
        int resultado = random.nextInt(6) + 1; // genera número del 1 al 6
        frecuencias[resultado - 1]++;
        txtResultado.setText("Resultado: " + resultado);
        actualizarGrafica();
    }

    private void actualizarGrafica() {
        barChart.getData().clear();
        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Frecuencia");

        for (int i = 0; i < 6; i++) {
            serie.getData().add(new XYChart.Data<>(String.valueOf(i + 1), frecuencias[i]));
        }

        barChart.getData().add(serie);
    }
}

