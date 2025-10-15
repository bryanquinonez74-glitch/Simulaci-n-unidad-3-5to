package com.brayansystem.mcejer5;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.Random;


public class MC5Controller {

    @FXML
    private TextField txtProbabilidad;

    @FXML
    private TextField txtMuestras;

    @FXML
    private Button btnGenerar;

    @FXML
    private TextArea txtResultado;

    @FXML
    private LineChart<Number, Number> chartResultados;

    private Random random = new Random();

    @FXML
    public void initialize() {
        btnGenerar.setOnAction(e -> onGenerar());
    }

    @FXML
    private void onGenerar() {
        try {
            double p = Double.parseDouble(txtProbabilidad.getText());
            int n = Integer.parseInt(txtMuestras.getText());

            txtResultado.clear();
            XYChart.Series<Number, Number> series = new XYChart.Series<>();
            series.setName("Valores generados");

            for (int i = 1; i <= n; i++) {
                double u = random.nextDouble();
                double valor;

                // Método de Composición
                if (u < p) {
                    valor = random.nextDouble(); // Uniforme(0,1)
                } else {
                    double u2 = random.nextDouble();
                    valor = -Math.log(1 - u2); // Exponencial(λ=1)
                }

                txtResultado.appendText(String.format("X%d = %.4f%n", i, valor));
                series.getData().add(new XYChart.Data<>(i, valor));
            }

            chartResultados.getData().clear();
            chartResultados.getData().add(series);

        } catch (NumberFormatException ex) {
            txtResultado.setText("⚠️ Error: Verifica los valores de entrada.");
        }
    }
}
