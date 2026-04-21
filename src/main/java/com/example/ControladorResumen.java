package com.example;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ControladorResumen {

    @FXML
    private Label txtPro;

    @FXML
    private Label txtComan;
    @FXML
    private Button btnAñadir;
    @FXML
    private Button btnPros;

    @FXML
    public void initialize() {
        txtPro.setText("Procesado por Camarero: " + Comanda.getVar().get("Camarero"));

    }

    public void mostrarResumen() {
        String resumen = Comanda.getVar().get("ResumenComanda");

        if (resumen != null) {
            txtComan.setText(resumen);
        } else {
            txtComan.setText("No hay pedidos registrados");
        }
    }

    private void cambiarVista(String rutaFXML) {
        try {
            URL resource = getClass().getResource(rutaFXML);
            if (resource == null) {
                throw new IOException("El archivo FXML no se encontró en la ruta: " + rutaFXML);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Stage stage = (Stage) btnAñadir.getScene().getWindow(); // Obtener la ventana actual
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Error", "No se pudo cargar la vista: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void mostrarMensaje(String titulo, String contenido, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(contenido);
        alert.showAndWait();
    }

    @FXML
    public void Añadir() {
        cambiarVista("seleComensal.fxml");

    }

    @FXML
    public void Procesar() {
        cambiarVista("mesas.fxml");
        Comanda.setVar("Comida", null);
        Comanda.setVar("Bebida", null);
        Comanda.setVar("Comensal", null);
        Comanda.setVar("Descuento", null);
        Comanda.setVar("Pago tarjeta", null);
        Comanda.setVar("ResumenComanda", null);
        Comanda.setVar("ComensalesAtendidos", null);

    }
}
