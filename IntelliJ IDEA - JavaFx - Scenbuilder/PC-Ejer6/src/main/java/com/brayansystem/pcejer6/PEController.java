package com.brayansystem.pcejer6;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.*;

public class PEController {
    @FXML private TextField txtMedia;
    @FXML private TextField txtDesv;
    @FXML private TextField txtCantidad;
    @FXML private TextArea txtResultado;
    @FXML private BarChart<String, Number> chartNormal;

    @FXML
    private void onGenerar() {
        try {
            double media = Double.parseDouble(txtMedia.getText());
            double desviacion = Double.parseDouble(txtDesv.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());

            Random rand = new Random();
            List<Double> valores = new ArrayList<>();

            StringBuilder sb = new StringBuilder();

            // Generar números con distribución normal (Box–Muller)
            for (int i = 0; i < cantidad; i++) {
                double u1 = rand.nextDouble();
                double u2 = rand.nextDouble();
                double z = Math.sqrt(-2.0 * Math.log(u1)) * Math.cos(2 * Math.PI * u2);
                double valor = media + desviacion * z;
                valores.add(valor);
                sb.append(String.format("%.4f\n", valor));
            }

            txtResultado.setText(sb.toString());

            // Crear histograma (agrupamos valores en intervalos)
            Map<Integer, Integer> frecuencias = new TreeMap<>();
            for (double v : valores) {
                int rango = (int) Math.round(v / 5.0) * 5; // agrupar por intervalos de 5
                frecuencias.put(rango, frecuencias.getOrDefault(rango, 0) + 1);
            }

            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName("Frecuencia de valores");

            for (Map.Entry<Integer, Integer> entry : frecuencias.entrySet()) {
                series.getData().add(new XYChart.Data<>(entry.getKey().toString(), entry.getValue()));
            }

            chartNormal.getData().clear();
            chartNormal.getData().add(series);

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Por favor ingrese valores válidos.");
        }
    }

    @FXML
    private void onLimpiar() {
        txtMedia.clear();
        txtDesv.clear();
        txtCantidad.clear();
        txtResultado.clear();
        chartNormal.getData().clear();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
