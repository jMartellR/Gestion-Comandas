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
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Controlador {
    private static final String[] NOMBRES_VALIDOS = { "Juan", "Sara", "Raul", "Ana" };

    @FXML
    private TextField textFieldLogin;
    @FXML
    private Button sig;
    @FXML
    private Label txtMesa;

    @FXML
    private void confirmar() {
        String nombreIngresado = textFieldLogin.getText().trim();

        if (esNombreValido(nombreIngresado)) {
            mostrarMensaje("Acceso permitido", "Bienvenido, " + nombreIngresado + "!", Alert.AlertType.INFORMATION);

            Comanda.setVar("Camarero", nombreIngresado);

            cambiarVista("com/example/mesas.fxml");
            // Aquí podrías cargar la siguiente pantalla o realizar la acción deseada
        } else {
            mostrarMensaje("Nombre no válido", "Por favor, ingrese un nombre válido (Juan, Sara, Raul, Ana).",
                    Alert.AlertType.ERROR);
            textFieldLogin.clear();
        }
    }

    @FXML
    private boolean esNombreValido(String nombre) {
        for (String valido : NOMBRES_VALIDOS) {
            if (valido.equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    @FXML
    private void cambiarVista(String rutaFXML) {
        try {
            URL resource = getClass().getResource("/" + rutaFXML);
            if (resource == null) {
                throw new IOException("El archivo FXML no se encontró en la ruta: " + rutaFXML);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Stage stage = (Stage) sig.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Error", "No se pudo cargar la vista: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void mostrarMensaje(String titulo, String contenido, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(contenido);
        alert.showAndWait();
    }

}
