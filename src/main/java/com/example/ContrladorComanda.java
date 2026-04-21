package com.example;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class ContrladorComanda {

    @FXML
    private CheckBox descuentoCheckBox;
    @FXML
    private CheckBox pagaConTarjetaCheckBox;
    @FXML
    private RadioButton pizzaRadioButton;
    @FXML
    private RadioButton hamburguesaRadioButton;
    @FXML
    private RadioButton platoCombinadoRadioButton;
    @FXML
    private RadioButton refrescoRadioButton;
    @FXML
    private RadioButton cervezaRadioButton;
    @FXML
    private RadioButton aguaRadioButton;
    @FXML
    private TextArea comentariosTextArea;
    @FXML
    private Button btnSiguiente;
    @FXML
    private Label labelMesa;
    @FXML
    private Label labelComensal;
    @FXML
    private Button btnCancelar;

    @FXML
    public void initialize() {
        labelMesa.setText(Comanda.getVar().get("Mesa"));
        labelComensal.setText("Comensal: " + Comanda.getVar().get("Comensal"));

        ToggleGroup grupoComida = pizzaRadioButton.getToggleGroup();
        ToggleGroup grupoBebida = refrescoRadioButton.getToggleGroup();

        grupoComida.selectToggle(null);
        grupoBebida.selectToggle(null);
    }

    @FXML
    private void cancelar() {
        cambiarVista("/com/example/seleComensal.fxml");
    }

    private void cambiarVista(String rutaFXML) {
        try {
            URL resource = getClass().getResource(rutaFXML);
            if (resource == null) {
                throw new IOException("El archivo FXML no se encontró en la ruta: " + rutaFXML);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Stage stage = (Stage) btnCancelar.getScene().getWindow(); // Obtener la ventana actual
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
    private void siguiente() {
        guardarSeleccion();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/resumenComanda.fxml"));
            Parent root = loader.load();

            // Obtener el controlador de la nueva vista
            ControladorResumen controladorResumen = loader.getController();
            controladorResumen.mostrarResumen(); // Pasar la comanda a la vista de resumen

            Stage stage = (Stage) btnSiguiente.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Error", "No se pudo cargar la vista de resumen", Alert.AlertType.ERROR);
        }
    }

    private void guardarSeleccion() {
        ToggleGroup grupoComida = pizzaRadioButton.getToggleGroup();
        ToggleGroup grupoBebida = refrescoRadioButton.getToggleGroup();

        RadioButton comidaSeleccionada = (RadioButton) grupoComida.getSelectedToggle();
        RadioButton bebidaSeleccionada = (RadioButton) grupoBebida.getSelectedToggle();

        String comensal = Comanda.getVar().get("Comensal");

        // Variables adicionales
        String descuento = descuentoCheckBox.isSelected() ? " (Descuento aplicado)" : "";
        String pagoTarjeta = pagaConTarjetaCheckBox.isSelected() ? " (Paga con tarjeta)" : "";

        if (comensal != null) {
            String pedido = "Comensal " + comensal + ": " +
                    (comidaSeleccionada != null ? comidaSeleccionada.getText() : "Sin comida") + " + " +
                    (bebidaSeleccionada != null ? bebidaSeleccionada.getText() : "Sin bebida") +
                    descuento + pagoTarjeta; // Agregar info de descuento y pago

            // Recuperar la lista actual de comandas y agregar el nuevo pedido
            String pedidosAnteriores = Comanda.getVar().get("ResumenComanda");
            if (pedidosAnteriores == null)
                pedidosAnteriores = "";

            pedidosAnteriores += pedido + "\n";

            Comanda.setVar("ResumenComanda", pedidosAnteriores);
        }
    }

}
